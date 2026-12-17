package excelvalidationtest.validation;

import cl.portafolio.excelvalidation.validation.MontoValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MontoValidatorTest {

    @Test
    public void deberiaAceptarMontoEntero() {

        boolean resultado =
                MontoValidator.esValido("150000");

        assertTrue(resultado);
    }

    @Test
    public void deberiaAceptarMontoDecimal() {

        boolean resultado =
                MontoValidator.esValido("150000.50");

        assertTrue(resultado);
    }

    @Test
    public void deberiaRechazarMontoNegativo() {

        boolean resultado =
                MontoValidator.esValido("-1000");

        assertFalse(resultado);
    }

    @Test
    public void deberiaRechazarMontoConTexto() {

        boolean resultado =
                MontoValidator.esValido("ABC");

        assertFalse(resultado);
    }

    @Test
    public void deberiaRechazarMontoVacio() {

        boolean resultado =
                MontoValidator.esValido("");

        assertFalse(resultado);
    }
}