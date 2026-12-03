package cl.portafolio.excelvalidation.model.response.base;
/**
 * Contrato común para los códigos de respuesta del sistema.
 *
 * Todo enum de respuesta debe proporcionar un identificador
 * y un mensaje comprensible para el consumidor del servicio.
 */

public interface CODES {

    int id();

    String msg();
}