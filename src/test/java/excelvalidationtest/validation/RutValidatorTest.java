package excelvalidationtest.validation;

import cl.portafolio.excelvalidation.validation.RutValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RutValidatorTest {

    @Test
    public void deberiaAceptarRutValido() {

        boolean resultado = RutValidator.esValido("12.345.678-5");

        assertTrue(resultado);
    }

    @Test
    public void deberiaRechazarRutInvalido() {

        boolean resultado = RutValidator.esValido("50.016.008-0");

        assertFalse(resultado);
    }

    @Test
    public void deberiaAceptarRutSinPuntos() {

        boolean resultado = RutValidator.esValido("12345678-5");

        assertTrue(resultado);
    }

    @Test
    public void deberiaRechazarRutVacio() {

        boolean resultado = RutValidator.esValido("");

        assertFalse(resultado);
    }
}