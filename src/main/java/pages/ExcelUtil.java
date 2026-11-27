package pages;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtil {
    public static Object[][] getData(String filePath, String sheetName) {
        String resolvedPath = resolvePath(filePath);

        try (FileInputStream fis = new FileInputStream(resolvedPath);
             Workbook wb = WorkbookFactory.create(fis)) {

            Sheet sheet = (sheetName != null && !sheetName.trim().isEmpty())
                    ? wb.getSheet(sheetName)
                    : null;

            if (sheet == null) {
                if (wb.getNumberOfSheets() > 0) {
                    sheet = wb.getSheetAt(0);
                } else {
                    throw new IllegalArgumentException("No worksheet found in Excel file: " + resolvedPath);
                }
            }

            int totalRows = sheet.getLastRowNum() + 1;
            if (totalRows <= 1) {
                return new Object[0][0];
            }

            int cols = sheet.getRow(0) != null ? sheet.getRow(0).getLastCellNum() : 0;
            Object[][] data = new Object[totalRows - 1][cols == 0 ? 1 : cols];
            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i < totalRows; i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    continue;
                }
                for (int j = 0; j < cols; j++) {
                    data[i - 1][j] = formatter.formatCellValue(
                        row.getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK));
                }
            }
            return data;
        } catch (FileNotFoundException e) {
            throw new RuntimeException("Excel file not found: " + resolvedPath, e);
        } catch (Exception e) {
            throw new RuntimeException("Failed to read Excel: " + resolvedPath + ". Check the file path or sheet name.", e);
        }
    }

    private static String resolvePath(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("Excel path cannot be empty");
        }

        Path path = Paths.get(filePath);
        if (!path.isAbsolute()) {
            path = Paths.get(System.getProperty("user.dir"), filePath);
        }
        return path.toString();
    }
}