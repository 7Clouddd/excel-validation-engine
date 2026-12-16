package cl.portafolio.excelvalidation.validation;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;


public class FechaValidator {

    private static final DateTimeFormatter[] FORMATOS_PERMITIDOS = {DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT), DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT), DateTimeFormatter.ofPattern("uuuu-MM-dd").withResolverStyle(ResolverStyle.STRICT)};
    private FechaValidator() {
    }
    public static boolean esValida(Cell celda, String valor) {

        if (celda == null || valor == null || valor.trim().isEmpty()) {
            return false;
        }

        if (celda.getCellType() == CellType.NUMERIC) {
            return DateUtil.isCellDateFormatted(celda);
        }
        String fecha = valor.trim();

        for (DateTimeFormatter formato : FORMATOS_PERMITIDOS) {
            try {
                LocalDate.parse(fecha, formato);
                return true;
            } catch (DateTimeParseException exception) {
                // Se prueba el siguiente formato permitido.
            }
        }
        return false;
    }
}