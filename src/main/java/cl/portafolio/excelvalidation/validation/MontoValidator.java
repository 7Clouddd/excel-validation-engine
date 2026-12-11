package cl.portafolio.excelvalidation.validation;

import java.math.BigDecimal;

/**
 * Valida montos numéricos utilizados en los registros del Excel.
 */
public class MontoValidator {

    private MontoValidator() {

    }

    /**
     * Comprueba que el valor sea numérico y no sea negativo.
     *
     * @return true cuando representa un monto válido
     */
    public static boolean esValido(String monto) {

        if (monto == null || monto.trim().isEmpty()) {
            return false;
        }
        String montoLimpio = monto.replace("$", "").replace(" ", "").trim();
        /*
         * Convierte formatos chilenos como 1.500.000,50
         * a un formato procesable por BigDecimal.
         */
        if (montoLimpio.matches("\\d{1,3}(\\.\\d{3})+(,\\d+)?")) {
            montoLimpio = montoLimpio.replace(".", "").replace(",", ".");
        } else {
            montoLimpio = montoLimpio.replace(",", ".");
        }
        try {
            BigDecimal valor = new BigDecimal(montoLimpio);

            return valor.compareTo(BigDecimal.ZERO) >= 0;

        } catch (NumberFormatException exception) {
            return false;
        }
    }
}