package cl.portafolio.excelvalidation.service;

import cl.portafolio.excelvalidation.model.response.ValidarExcelResponse;
import cl.portafolio.excelvalidation.model.response.codes.ValidarExcelResponseCodes;
import cl.portafolio.excelvalidation.validation.ArchivoValidator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Slf4j
@Service
public class ExcelDomainService {

    private final ExcelValidationService excelValidationService;

    public ExcelDomainService(ExcelValidationService excelValidationService) {
        this.excelValidationService = excelValidationService;
    }

    public ValidarExcelResponse validarExcel(MultipartFile archivo, UUID trxId) {
        return validarExcel(archivo, trxId, false, null);
    }

    public ValidarExcelResponse validarExcel(MultipartFile archivo, UUID trxId,
                                             boolean vistaPrevia, String reglas) {
        if (ArchivoValidator.estaVacio(archivo)) {
            return new ValidarExcelResponse(ValidarExcelResponseCodes.AN);
        }

        if (!ArchivoValidator.tieneExtensionPermitida(archivo)) {
            return new ValidarExcelResponse(ValidarExcelResponseCodes.FI);
        }

        if (ArchivoValidator.superaTamanoMaximo(archivo)) {
            return new ValidarExcelResponse(ValidarExcelResponseCodes.AT);
        }

        try {
            log.info("{} Inicio validación archivo {}", trxId, archivo.getOriginalFilename());

            ValidarExcelResponse response =
                    excelValidationService.validarContenido(archivo, vistaPrevia, reglas);

            log.info("{} Fin validación archivo {}", trxId, archivo.getOriginalFilename());
            return response;
        } catch (Exception exception) {
            log.error("{} Error validando archivo", trxId, exception);
            return new ValidarExcelResponse(ValidarExcelResponseCodes.NFP);
        }
    }
}