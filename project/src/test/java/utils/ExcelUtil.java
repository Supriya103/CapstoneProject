package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {
	public static String getCellData(String filePath, String sheetName, int rowNum, int colNum) {
        File resolved = resolvePath(filePath);
        if (!resolved.isFile()) {
            String msg = " Excel file NOT FOUND at: " + resolved.getAbsolutePath();
            System.err.println(msg);
            throw new RuntimeException(msg);
        }

        try (FileInputStream fis = new FileInputStream(resolved);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                String msg = " Sheet '" + sheetName + "' not found in: " + resolved.getAbsolutePath()
                        + " | Available sheets: " + getSheetNames(workbook);
                System.err.println(msg);
                throw new RuntimeException(msg);
            }

            Row row = sheet.getRow(rowNum);
            if (row == null) {
                String msg = " Row " + rowNum + " not found in sheet '" + sheetName
                        + "'. Last row index present: " + sheet.getLastRowNum()
                        + " (remember: rows are 0-based; your first data row is likely 1 if row 0 has headers)";
                System.err.println(msg);
                throw new RuntimeException(msg);
            }

            Cell cell = row.getCell(colNum);
            if (cell == null) {
                String msg = " Cell not found at row=" + rowNum + ", col=" + colNum
                        + " in sheet '" + sheetName + "'.";
                System.err.println(msg);
                throw new RuntimeException(msg);
            }

            DataFormatter fmt = new DataFormatter();
            return fmt.formatCellValue(cell);
        } catch (IOException e) {
            String msg = " Error reading Excel file: " + e.getMessage();
            System.err.println(msg);
            throw new RuntimeException(msg, e);
        }
    }

    /** Convenience: returns list of sheet names */
    public static List<String> getSheetNames(String filePath) {
        File resolved = resolvePath(filePath);
        List<String> names = new ArrayList<>();
        if (!resolved.isFile()) return names;

        try (FileInputStream fis = new FileInputStream(resolved);
             Workbook workbook = new XSSFWorkbook(fis)) {
            return getSheetNames(workbook);
        } catch (IOException ignored) {
            return names;
        }
    }

    // ---------- private helpers ----------

    private static List<String> getSheetNames(Workbook wb) {
        List<String> names = new ArrayList<>();
        for (int i = 0; i < wb.getNumberOfSheets(); i++) {
            names.add(wb.getSheetName(i));
        }
        return names;
    }

    private static File resolvePath(String filePath) {
        File f = new File(filePath);
        if (f.isFile()) return f;

        // Try <projectRoot>/<provided>
        File fromRoot = new File(System.getProperty("user.dir"), filePath);
        if (fromRoot.isFile()) return fromRoot;

        // If only a filename was given, try <projectRoot>/testdata/<filename>
        if (!filePath.contains(File.separator)) {
            File inTestdata = new File(System.getProperty("user.dir") + File.separator + "testdata", filePath);
            if (inTestdata.isFile()) return inTestdata;
        }

        // As a last attempt, if they passed just the name, also try src/test/resources
        if (!filePath.contains(File.separator)) {
            File inResources = new File(System.getProperty("user.dir") + File.separator + "src"
                    + File.separator + "test" + File.separator + "resources", filePath);
            return inResources;
        }

        return fromRoot;
    }
}
