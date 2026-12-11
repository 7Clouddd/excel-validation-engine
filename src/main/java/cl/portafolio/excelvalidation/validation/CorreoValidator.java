package cl.portafolio.excelvalidation.validation;

import java.util.regex.Pattern;

/**
 * Valida la estructura básica de una dirección de correo electrónico.
 */
public class CorreoValidator {

    private static final Pattern PATRON_CORREO = Pattern.compile(
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    private CorreoValidator() {
    }

    /**
     * Comprueba que el correo contenga una estructura válida.
     *
     * @return true cuando el formato es válido
     */
    public static boolean esValido(String correo) {

        if (correo == null || correo.trim().isEmpty()) {
            return false;
        }

        return PATRON_CORREO.matcher(correo.trim()).matches();
    }
}