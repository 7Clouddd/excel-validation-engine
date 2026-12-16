package cl.portafolio.excelvalidation.model.response;

import cl.portafolio.excelvalidation.model.ErrorValidacion;
import cl.portafolio.excelvalidation.model.response.base.ServiceResponse;
import cl.portafolio.excelvalidation.model.response.codes.ValidarExcelResponseCodes;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
/**
 * Contiene el resultado general de la validación de un archivo.
 *
 * Además del código de respuesta, entrega estadísticas y el detalle
 * de los errores encontrados.
 */
@Getter
@Setter
public class ValidarExcelResponse extends ServiceResponse<ValidarExcelResponseCodes> {
    private int totalRegistros;
    private int totalValidos;
    private int totalInvalidos;
    private List<ErrorValidacion> errores = new ArrayList<>();

    private List<String> columnas = new ArrayList<>();

    public ValidarExcelResponse(ValidarExcelResponseCodes code) { super(code); }

    public ValidarExcelResponse() { super(ValidarExcelResponseCodes.ERR_0); }
}