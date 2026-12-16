package cl.portafolio.excelvalidation.model.response.codes;

import cl.portafolio.excelvalidation.model.response.base.CODES;
/**
 * Resultados posibles durante el proceso de validación de un Excel.
 *
 * Los códigos permiten diferenciar errores de entrada,
 * errores de procesamiento y validaciones exitosas.
 */

public enum ValidarExcelResponseCodes implements CODES {
    // Errores relacionados con el archivo recibido.

    AN(10, "ARCHIVO NECESARIO"),
    FI(11, "FORMATO DE ARCHIVO INVALIDO"),
    SE(12, "ARCHIVO SIN ENCABEZADOS"),
    AT(13, "EL ARCHIVO SUPERA EL TAMAÑO MÁXIMO DE 10 MB"),
    CI(14, "SELECCIONA AL MENOS UNA COLUMNA PARA VALIDAR"),
    NFP(20, "NO FUE POSIBLE PROCESAR EL ARCHIVO"),
    // Errores generales del procesamiento.
    ERR_0(0, "SIN RESPUESTA"),
    OK(1, "ARCHIVO VALIDADO CORRECTAMENTE");

    private final int id;
    private final String msg;

    ValidarExcelResponseCodes(int id, String msg) {
        this.id = id;
        this.msg = msg;
    }

    @Override
    public int id() {
        return id;
    }

    @Override
    public String msg() {
        return msg;
    }
}
