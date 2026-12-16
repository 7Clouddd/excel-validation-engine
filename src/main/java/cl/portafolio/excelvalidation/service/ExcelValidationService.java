package cl.portafolio.excelvalidation.service;

import cl.portafolio.excelvalidation.model.ErrorValidacion;
import cl.portafolio.excelvalidation.model.ReglaColumna;
import cl.portafolio.excelvalidation.model.response.ValidarExcelResponse;
import cl.portafolio.excelvalidation.model.response.codes.ValidarExcelResponseCodes;
import cl.portafolio.excelvalidation.validation.CorreoValidator;
import cl.portafolio.excelvalidation.validation.MontoValidator;
import cl.portafolio.excelvalidation.validation.RutValidator;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import cl.portafolio.excelvalidation.validation.FechaValidator;
import org.apache.poi.ss.usermodel.Cell;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

import java.io.IOException;
/**
 * Procesa el contenido de archivos Excel mediante Apache POI.
 *
 * Recorre la primera hoja, aplica las validaciones iniciales
 * y calcula las estadísticas del resultado.
 */
@Service
public class ExcelValidationService {


    /**
     * Abre el archivo y ejecuta la validación sobre su primera hoja.
     *
     * @param archivo archivo Excel recibido
     * @return resultado con estadísticas y errores encontrados
     * @throws IOException cuando el archivo no puede ser leído
     */
    public ValidarExcelResponse validarContenido(MultipartFile archivo) throws IOException {
        return validarContenido(archivo, false);
    }
    public ValidarExcelResponse validarContenido(MultipartFile archivo, boolean vistaPrevia) throws IOException {
        return validarContenido(archivo, vistaPrevia, null);
    }
    public ValidarExcelResponse validarContenido(MultipartFile archivo, boolean vistaPrevia, String reglasRecibidas) throws IOException {
        ValidarExcelResponse response = new ValidarExcelResponse();

        try (Workbook workbook = WorkbookFactory.create(archivo.getInputStream())) {
            if (workbook.getNumberOfSheets() == 0) {
                response.asignarCodigo(ValidarExcelResponseCodes.SE);
                return response;
            }
            Sheet hoja = workbook.getSheetAt(0);
            Row encabezados = hoja.getRow(0);
            if (encabezados == null || encabezados.getLastCellNum() <= 0) {
                response.asignarCodigo(ValidarExcelResponseCodes.SE);
                return response;
            }
            if (vistaPrevia) {
                DataFormatter formatter = new DataFormatter();
                for (int columna = 0; columna < encabezados.getLastCellNum(); columna++) {
                    String nombre = formatter.formatCellValue(encabezados.getCell(columna)).trim();
                    if (nombre.isEmpty()) {
                        nombre = "Columna " + (columna + 1);
                    }
                    response.getColumnas().add(nombre);
                }
            } else {

                Set<Integer> columnasObligatorias =
                        obtenerColumnasObligatorias(reglasRecibidas);

                procesarRegistros(
                        hoja,
                        encabezados,
                        response,
                        columnasObligatorias
                );
            }
            response.asignarCodigo(ValidarExcelResponseCodes.OK);

        }
        return response;
    }

    private Set<Integer> obtenerColumnasObligatorias(
            String columnasRecibidas) {

        Set<Integer> columnasObligatorias = new HashSet<Integer>();

        if (columnasRecibidas == null ||
                columnasRecibidas.trim().isEmpty()) {

            return columnasObligatorias;
        }

        String[] valores = columnasRecibidas.split(",");

        for (String valor : valores) {
            columnasObligatorias.add(Integer.parseInt(valor));
        }

        return columnasObligatorias;
    }
    /**
     * Recorre las filas con información y actualiza las estadísticas.
     */
    private void procesarRegistros(Sheet hoja, Row encabezados, ValidarExcelResponse response, Set<Integer> columnasObligatorias) {
        DataFormatter formatter = new DataFormatter();
        int totalRegistros = 0;
        int totalInvalidos = 0;
        Set<String> rutsEncontrados = new HashSet<String>();
        for (int numeroFila = 1;
             numeroFila <= hoja.getLastRowNum();
             numeroFila++) {
            Row fila = hoja.getRow(numeroFila);
            if (filaVacia(fila, formatter)) {
                continue;
            }
            totalRegistros++;

            boolean registroInvalido = validarCamposObligatorios(fila, encabezados, formatter, response, rutsEncontrados,columnasObligatorias);
            if (registroInvalido) {
                totalInvalidos++;
            }
        }

        response.setTotalRegistros(totalRegistros);
        response.setTotalInvalidos(totalInvalidos);
        response.setTotalValidos(totalRegistros - totalInvalidos);
    }
    /**
     * Valida los campos obligatorios y las reglas asociadas a cada columna.
     *
     * @return true cuando el registro contiene al menos un error
     */
    private boolean validarCamposObligatorios(Row fila, Row encabezados, DataFormatter formatter, ValidarExcelResponse response, Set<String> rutsEncontrados, Set<Integer> columnasObligatorias) {
        boolean registroInvalido = false;
        for (int numeroColumna = 0;
             numeroColumna < encabezados.getLastCellNum();
             numeroColumna++) {
            if (!columnasObligatorias.contains(numeroColumna)) {
                continue;
            }
            String nombreColumna = formatter.formatCellValue(encabezados.getCell(numeroColumna)).trim();
            ReglaColumna regla = detectarRegla(nombreColumna);
            if (regla == ReglaColumna.OMITIR) {
                continue;
            }
            Cell celda = fila.getCell(numeroColumna);
            String valor = formatter.formatCellValue(celda);
            String descripcion = null;
            if (valor.trim().isEmpty()) {
                if (valor.trim().isEmpty()) {
                    descripcion = "El campo es obligatorio";
                } else {
                    continue;
                }
            } else if (regla == ReglaColumna.RUT && !RutValidator.esValido(valor)) {
                descripcion = "El RUT ingresado no es válido";
            } else if (regla == ReglaColumna.CORREO && !CorreoValidator.esValido(valor)) {
                descripcion = "El correo ingresado no tiene un formato válido";
            } else if (regla == ReglaColumna.MONTO && !MontoValidator.esValido(valor)) {
                descripcion = "El monto debe ser numérico y no puede ser negativo";
            } else if (regla == ReglaColumna.FECHA && !FechaValidator.esValida(celda, valor)) {
                descripcion = "La fecha ingresada no tiene un formato válido";
            } else if (regla == ReglaColumna.RUT && !rutsEncontrados.add(normalizarRut(valor))) {
                descripcion = "El RUT está repetido dentro del archivo";
            }
            if (descripcion != null) {
                if (nombreColumna.isEmpty()) {
                    nombreColumna = "Columna " + (numeroColumna + 1);
                }
                response.getErrores().add(new ErrorValidacion(fila.getRowNum() + 1, nombreColumna, valor, descripcion));
                registroInvalido = true;
            }
        }
        return registroInvalido;
    }
    private ReglaColumna detectarRegla(String nombreColumna) {
        String nombre = nombreColumna.trim().toUpperCase(Locale.ROOT);

        if (nombre.equals("RUT") || nombre.startsWith("RUT ")) {
            return ReglaColumna.RUT;
        }
        if (nombre.equals("CORREO") || nombre.equals("EMAIL")) {
            return ReglaColumna.CORREO;
        }
        if (nombre.equals("MONTO")) {
            return ReglaColumna.MONTO;
        }
        if (nombre.contains("FECHA")) {
            return ReglaColumna.FECHA;
        }
        return ReglaColumna.OBLIGATORIO;
    }

    /**
     * Elimina los caracteres de formato para comparar RUT equivalentes.
     */
    private String normalizarRut(String rut) {
        return rut.replace(".", "").replace("-", "").replace(" ", "").toUpperCase(); }
    /**
     * Determina si una fila completa debe ignorarse.
     *
     * @return true cuando la fila no contiene ningún valor
     */
    private boolean filaVacia(Row fila, DataFormatter formatter) {
        if (fila == null) {
            return true;
        }
        for (int numeroColumna = 0;
             numeroColumna < fila.getLastCellNum();
             numeroColumna++) {
            String valor = formatter.formatCellValue(fila.getCell(numeroColumna));
            if (!valor.trim().isEmpty()) {
                return false;
            }
        }

        return true;
    }
}