package utilities;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtils {

    public static String getData(String filePath, String sheetName, int row, int column) {

        String value = "";

        try {
            FileInputStream file = new FileInputStream(filePath);
            Workbook workbook = WorkbookFactory.create(file);
            Sheet sheet = workbook.getSheet(sheetName);

            value = sheet.getRow(row).getCell(column).toString();

            workbook.close();
            file.close();

        } catch (Exception e) {
            System.out.println("Excel read error: " + e.getMessage());
        }

        return value;
    }
}