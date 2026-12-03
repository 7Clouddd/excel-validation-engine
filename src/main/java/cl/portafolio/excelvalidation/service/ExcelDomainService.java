package cl.portafolio.excelvalidation.service;

import cl.portafolio.excelvalidation.model.response.ValidarExcelResponse;
import cl.portafolio.excelvalidation.model.response.codes.ValidarExcelResponseCodes;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;
/**
 * Coordina la validación de los archivos recibidos desde el controller.
 *
 * Verifica las condiciones generales del archivo y delega la lectura
 * de su contenido a ExcelValidationService.
 */
@Slf4j
@Service
public class ExcelDomainService {

    private final ExcelValidationService excelValidationService;

    public ExcelDomainService(ExcelValidationService excelValidationService) {
        this.excelValidationService = excelValidationService;
    }

    public ValidarExcelResponse validarExcel(MultipartFile archivo, UUID trxId) {

        if (archivo == null || archivo.isEmpty()) {
            return new ValidarExcelResponse(ValidarExcelResponseCodes.AN);
        }

        if (!extensionValida(archivo.getOriginalFilename())) {
            return new ValidarExcelResponse(ValidarExcelResponseCodes.FI);
        }

        try {
            log.info("{} Inicio validación archivo {}", trxId, archivo.getOriginalFilename());

            ValidarExcelResponse response = excelValidationService.validarContenido(archivo);
            log.info("{} Fin validación archivo {}", trxId, archivo.getOriginalFilename());
            return response;

        } catch (Exception exception) {
            log.error("{} Error validando archivo", trxId, exception);
            return new ValidarExcelResponse(ValidarExcelResponseCodes.NFP);
        }
    }
    /**
     * Comprueba si el nombre termina en una extensión Excel permitida.
     *
     * @param nombreArchivo nombre original del archivo
     * @return true cuando la extensión es XLS o XLSX
     */
    private boolean extensionValida(String nombreArchivo) {
        if (nombreArchivo == null) {
            return false;
        }
        String nombre = nombreArchivo.toLowerCase();

        return nombre.endsWith(".xls") || nombre.endsWith(".xlsx");
    }
}