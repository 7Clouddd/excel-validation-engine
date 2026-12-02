package cl.portafolio.excelvalidation.model.response;

import cl.portafolio.excelvalidation.model.ErrorValidacion;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class ValidarExcelResponse {

    private boolean exitoso;
    private String mensaje;

    private int totalRegistros;
    private int totalValidos;
    private int totalInvalidos;

    private List<ErrorValidacion> errores = new ArrayList<>();
}