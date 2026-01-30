package utilities;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import testBase.Base;


public class TestUtill extends Base {
	
	public static long PAGE_LOAD_TIMEOUT = 20; 
    public static long IMPLICIT_WAIT = 20;
    public static String TESTDATA_SHEET_PATH =
            System.getProperty("user.home") + "\\Desktop\\FreeCRMtestData.xlsx";

    public void switchtoFrame() {
        driver.switchTo().frame("mainpanel");
    }

    public static Object[][] getTestData(String sheetName) {

        Object[][] data = null;

        try (FileInputStream file = new FileInputStream(TESTDATA_SHEET_PATH)) {

            Workbook book = WorkbookFactory.create(file);
            Sheet sheet = book.getSheet(sheetName);

            if (sheet == null) {
                throw new RuntimeException("Sheet not found: '" + sheetName + "'. Check Excel tab name!");
            }

            int rowCount = sheet.getLastRowNum();
            int colCount = sheet.getRow(0).getLastCellNum();

            data = new Object[rowCount][colCount];
            DataFormatter formatter = new DataFormatter();

            for (int i = 0; i < rowCount; i++) {
                Row row = sheet.getRow(i + 1); // skip header
                for (int j = 0; j < colCount; j++) {
                    data[i][j] = formatter.formatCellValue(row.getCell(j));
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Unable to read Excel file at: " + TESTDATA_SHEET_PATH);
        }

        return data;
    }
}


