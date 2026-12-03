package cl.portafolio.excelvalidation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la aplicación web.
 *
 * Inicializa Spring Boot y registra automáticamente los componentes
 * ubicados dentro del paquete cl.portafolio.excelvalidation.
 */

@SpringBootApplication
public class ExcelValidationEngineApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExcelValidationEngineApplication.class, args);
    }
}