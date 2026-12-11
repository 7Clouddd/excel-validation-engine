package cl.portafolio.excelvalidation.validation;

/**
 * Valida RUT chilenos utilizando el algoritmo módulo 11.
 */
public class RutValidator {

    private RutValidator() {
    }

    /**
     * Verifica el formato y el dígito verificador de un RUT.
     *
     * RUT con o sin puntos y guion
     * @return true cuando el RUT es válido
     */
    public static boolean esValido(String rut) {

        if (rut == null || rut.trim().isEmpty()) {
            return false;
        }

        String rutLimpio = rut.replace(".", "").replace("-", "").trim().toUpperCase();
        if (rutLimpio.length() < 2) {
            return false;
        }
        String cuerpo = rutLimpio.substring(0, rutLimpio.length() - 1);
        char digitoRecibido = rutLimpio.charAt(rutLimpio.length() - 1);
        if (!cuerpo.matches("\\d+")) {
            return false;
        }
        int suma = 0;
        int multiplicador = 2;
        for (int posicion = cuerpo.length() - 1; posicion >= 0; posicion--) {
            int numero = Character.getNumericValue(cuerpo.charAt(posicion));
            suma += numero * multiplicador;
            multiplicador++;
            if (multiplicador > 7) {
                multiplicador = 2;
            }
        }
        int resultado = 11 - (suma % 11);
        char digitoCalculado;

        if (resultado == 11) {
            digitoCalculado = '0';
        } else if (resultado == 10) {
            digitoCalculado = 'K';
        } else {
            digitoCalculado = Character.forDigit(resultado, 10);
        }
        return digitoCalculado == digitoRecibido;
    }
}