package cl.portafolio.excelvalidation.model.response.base;

import lombok.Getter;
/**
 * Respuesta base utilizada por los procesos de la aplicación.
 *
 * Centraliza el código y mensaje para evitar repetir estos atributos
 * en cada response específico.
 *
 * @param <T> tipo de código permitido por la respuesta
 */
@Getter
public abstract class ServiceResponse<T extends CODES> {

    private int responseCode;
    private String responseMessage;

    protected ServiceResponse(T code) {
        asignarCodigo(code);
    }

    public void asignarCodigo(T code) {
        responseCode = code.id();
        responseMessage = code.msg();
    }
}