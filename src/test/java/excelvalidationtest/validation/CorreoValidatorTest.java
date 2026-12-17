package excelvalidationtest.validation;

import cl.portafolio.excelvalidation.validation.CorreoValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CorreoValidatorTest {

    @Test
    public void deberiaAceptarCorreoValido() {

        boolean resultado =
                CorreoValidator.esValido("contacto@empresa.cl");

        assertTrue(resultado);
    }

    @Test
    public void deberiaRechazarCorreoSinArroba() {

        boolean resultado =
                CorreoValidator.esValido("contactoempresa.cl");

        assertFalse(resultado);
    }

    @Test
    public void deberiaRechazarCorreoSinDominio() {

        boolean resultado =
                CorreoValidator.esValido("contacto@");

        assertFalse(resultado);
    }

    @Test
    public void deberiaRechazarCorreoVacio() {

        boolean resultado =
                CorreoValidator.esValido("");

        assertFalse(resultado);
    }
}