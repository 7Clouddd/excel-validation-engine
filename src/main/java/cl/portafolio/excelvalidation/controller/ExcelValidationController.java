package cl.portafolio.excelvalidation.controller;

import cl.portafolio.excelvalidation.model.response.ValidarExcelResponse;
import cl.portafolio.excelvalidation.service.ExcelDomainService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

/**
 * Controller para la carga y validacion de archivos Excel.
 */
@RestController
@RequestMapping("/excel")
public class ExcelValidationController {

    private final ExcelDomainService excelDomainService;

    public ExcelValidationController(ExcelDomainService excelDomainService) {
        this.excelDomainService = excelDomainService;
    }

    /**
     * Recibe el archivo seleccionado y retorna el resultado de la validacion.
     *
     * archivo archivo Excel
     * trxId identificador de la transaccion
     * @return resultado del proceso
     */
    @PostMapping(value = "/validar", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ValidarExcelResponse> validarExcel(
            @RequestParam("archivo") MultipartFile archivo,
            @RequestParam(required = false) UUID trxId,
            @RequestParam(name = "vistaPrevia", defaultValue = "false") boolean vistaPrevia,
            @RequestParam(name = "reglas", required = false) String reglas) {

        if (trxId == null) {
            trxId = UUID.randomUUID();
        }

        ValidarExcelResponse response =
                excelDomainService.validarExcel(archivo, trxId, vistaPrevia, reglas);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}