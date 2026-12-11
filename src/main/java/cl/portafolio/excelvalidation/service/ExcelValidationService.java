package cl.portafolio.excelvalidation.service;

import cl.portafolio.excelvalidation.model.ErrorValidacion;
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
            procesarRegistros(hoja, encabezados, response);
            response.asignarCodigo(ValidarExcelResponseCodes.OK);
        }
        return response;
    }

    /**
     * Recorre las filas con información y actualiza las estadísticas.
     */
    private void procesarRegistros(Sheet hoja, Row encabezados, ValidarExcelResponse response) {
        DataFormatter formatter = new DataFormatter();
        int totalRegistros = 0;
        int totalInvalidos = 0;
        for (int numeroFila = 1;
             numeroFila <= hoja.getLastRowNum();
             numeroFila++) {
            Row fila = hoja.getRow(numeroFila);
            if (filaVacia(fila, formatter)) {
                continue;
            }
            totalRegistros++;

            boolean registroInvalido = validarCamposObligatorios(fila, encabezados, formatter, response
            );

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
    private boolean validarCamposObligatorios(Row fila, Row encabezados, DataFormatter formatter, ValidarExcelResponse response) {
        boolean registroInvalido = false;
        for (int numeroColumna = 0;
             numeroColumna < encabezados.getLastCellNum();
             numeroColumna++) {
            String nombreColumna = formatter.formatCellValue(encabezados.getCell(numeroColumna)).trim();
            String valor = formatter.formatCellValue(fila.getCell(numeroColumna)).trim();

            if (valor.isEmpty()) {
                if (nombreColumna.isEmpty()) {
                    nombreColumna = "Columna " + (numeroColumna + 1);
                }
                ErrorValidacion error = new ErrorValidacion(fila.getRowNum() + 1, nombreColumna, valor, "El campo es obligatorio");
                response.getErrores().add(error);
                registroInvalido = true;

            } else if ("RUT".equalsIgnoreCase(nombreColumna)
                    && !RutValidator.esValido(valor)) {

                ErrorValidacion error = new ErrorValidacion(fila.getRowNum() + 1, nombreColumna, valor, "El RUT ingresado no es válido");
                response.getErrores().add(error);
                registroInvalido = true;

            } else if ("CORREO".equalsIgnoreCase(nombreColumna)
                    && !CorreoValidator.esValido(valor)) {

                ErrorValidacion error = new ErrorValidacion(fila.getRowNum() + 1, nombreColumna, valor, "El correo ingresado no tiene un formato válido");
                response.getErrores().add(error);
                registroInvalido = true;

            } else if ("MONTO".equalsIgnoreCase(nombreColumna)
                    && !MontoValidator.esValido(valor)) {
                ErrorValidacion error = new ErrorValidacion(fila.getRowNum() + 1, nombreColumna, valor, "El monto debe ser numérico y no puede ser negativo");
                response.getErrores().add(error);
                registroInvalido = true;
            }
        }
        return registroInvalido;
    }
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