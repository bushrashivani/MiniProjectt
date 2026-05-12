package Utils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.DateUtil;
import java.io.*;
import java.text.SimpleDateFormat;

public class ExcelUtils {
    // Separate files for input and output
    private static final String INPUT_FILE = System.getProperty("user.dir") + "/data/TestData.xlsx";
    private static final String OUTPUT_FILE = System.getProperty("user.dir") + "/reports/TestResults.xlsx";

    private static Workbook resultWorkbook;
    private static Sheet resultSheet;

    static {
        // Ensure TestData.xlsx exists with default values
        createDefaultTestData();

        // Prepare TestResults.xlsx for logging
        resultWorkbook = new XSSFWorkbook();
        resultSheet = resultWorkbook.createSheet("Results");

        Row header = resultSheet.createRow(0);
        CellStyle headerStyle = resultWorkbook.createCellStyle();
        Font headerFont = resultWorkbook.createFont();
        headerFont.setBold(true);
        headerStyle.setFont(headerFont);

        String[] headers = {"Test Name", "Status", "Expected Result", "Actual Result"};
        for (int i = 0; i < headers.length; i++) {
            Cell cell = header.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
            resultSheet.setColumnWidth(i, 8000);
        }
    }

    // Auto-create TestData.xlsx if missing
    private static void createDefaultTestData() {
        File file = new File(INPUT_FILE);
        File parentDir = file.getParentFile();

        // Create /data folder if it doesn't exist
        if (!parentDir.exists()) {
            parentDir.mkdirs();
        }

        if (!file.exists()) {
            try (Workbook wb = new XSSFWorkbook()) {
                Sheet sheet = wb.createSheet("TestData");

                Row header = sheet.createRow(0);
                header.createCell(0).setCellValue("TestName");
                header.createCell(1).setCellValue("ExpectedCount");

                Row row = sheet.createRow(1);
                row.createCell(0).setCellValue("CompletedProjects");
                row.createCell(1).setCellValue(27); // numeric default expected count

                try (FileOutputStream fos = new FileOutputStream(INPUT_FILE)) {
                    wb.write(fos);
                }
                System.out.println("Created default TestData.xlsx at: " + INPUT_FILE);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // Read expected values from TestData.xlsx
    public static synchronized String readData(String sheetName, String testName, String columnName) {
        try (FileInputStream fis = new FileInputStream(INPUT_FILE);
             Workbook wb = WorkbookFactory.create(fis)) {

            Sheet sheet = wb.getSheet(sheetName);
            if (sheet == null) return null;

            Row headerRow = sheet.getRow(0);
            int colIndex = -1;
            for (int i = 0; i < headerRow.getLastCellNum(); i++) {
                if (headerRow.getCell(i).getStringCellValue().equalsIgnoreCase(columnName)) {
                    colIndex = i;
                    break;
                }
            }
            if (colIndex == -1) return null;

            for (int r = 1; r <= sheet.getLastRowNum(); r++) {
                Row row = sheet.getRow(r);
                if (row != null && row.getCell(0).getStringCellValue().equalsIgnoreCase(testName)) {
                    Cell cell = row.getCell(colIndex);
                    if (cell == null) return null;

                    switch (cell.getCellType()) {
                        case STRING:
                            return cell.getStringCellValue();
                        case NUMERIC:
                            if (DateUtil.isCellDateFormatted(cell)) {
                                return new SimpleDateFormat("dd/MM/yyyy").format(cell.getDateCellValue());
                            }
                            double num = cell.getNumericCellValue();
                            if (num == Math.floor(num)) {
                                return String.valueOf((long) num); // avoid 27.0
                            }
                            return String.valueOf(num);
                        case BOOLEAN:
                            return String.valueOf(cell.getBooleanCellValue());
                        case FORMULA:
                            return cell.getCellFormula();
                        case BLANK:
                            return "";
                        default:
                            return "";
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Write results into TestResults.xlsx
    public static synchronized void writeResult(String testName, String status, String expected, String actual) {
        try {
            int rowCount = resultSheet.getLastRowNum() + 1;
            Row row = resultSheet.createRow(rowCount);

            row.createCell(0).setCellValue(testName);

            Cell statusCell = row.createCell(1);
            statusCell.setCellValue(status);

            CellStyle style = resultWorkbook.createCellStyle();
            Font font = resultWorkbook.createFont();
            if ("PASS".equalsIgnoreCase(status)) {
                font.setColor(IndexedColors.GREEN.getIndex());
            } else {
                font.setColor(IndexedColors.RED.getIndex());
            }
            style.setFont(font);
            statusCell.setCellStyle(style);

            row.createCell(2).setCellValue(expected);
            row.createCell(3).setCellValue(actual);

            for (int i = 0; i < 4; i++) resultSheet.autoSizeColumn(i);

            try (FileOutputStream fos = new FileOutputStream(OUTPUT_FILE)) {
                resultWorkbook.write(fos);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void closeWorkbook() {
        try {
            resultWorkbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
