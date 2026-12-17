package excelvalidationtest.validation;

import cl.portafolio.excelvalidation.validation.FechaValidator;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FechaValidatorTest {

    @Test public void deberiaAceptarFechaExcelValida() throws Exception {

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet();
        Row row = sheet.createRow(0);
        Cell cell = row.createCell(0);

        cell.setCellValue(new Date());

        CreationHelper creationHelper = workbook.getCreationHelper();

        CellStyle estiloFecha = workbook.createCellStyle();

        estiloFecha.setDataFormat(creationHelper.createDataFormat().getFormat("dd/MM/yyyy"));
        cell.setCellStyle(estiloFecha);
        boolean resultado = FechaValidator.esValida(cell, "17/12/2026");
        assertTrue(resultado);
        workbook.close();
    }
    @Test public void deberiaRechazarTextoComoFecha() throws Exception {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet();
        Row row = sheet.createRow(0);
        Cell cell = row.createCell(0);

        cell.setCellValue("esto-no-es-una-fecha");

        boolean resultado = FechaValidator.esValida(cell, "esto-no-es-una-fecha");
        assertFalse(resultado);
        workbook.close();
    }

    @Test
    public void deberiaRechazarFechaVacia() throws Exception {

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet();
        Row row = sheet.createRow(0);
        Cell cell = row.createCell(0);

        boolean resultado =
                FechaValidator.esValida(cell, "");

        assertFalse(resultado);

        workbook.close();
    }
}