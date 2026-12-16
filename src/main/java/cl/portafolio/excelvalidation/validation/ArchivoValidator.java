package cl.portafolio.excelvalidation.validation;
import org.springframework.web.multipart.MultipartFile;

public class ArchivoValidator {
    private static final long TAMANO_MAXIMO = 10 * 1024 * 1024;
    private ArchivoValidator() {
    }
    public static boolean estaVacio(MultipartFile archivo) {
        return archivo == null || archivo.isEmpty();
    }
    public static boolean superaTamanoMaximo(MultipartFile archivo) {
        return archivo != null && archivo.getSize() > TAMANO_MAXIMO;
    }
    public static boolean tieneExtensionPermitida(MultipartFile archivo) {
        if (archivo == null || archivo.getOriginalFilename() == null) {
            return false;
        }
        String nombre = archivo.getOriginalFilename().toLowerCase();

        return nombre.endsWith(".xls") || nombre.endsWith(".xlsx");
    }
}