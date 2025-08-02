package Utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;

public class ExcelReader {

    private Workbook workbook;
    private Sheet sheet;
    private String filePath;

    public ExcelReader(String filePath, String sheetName) {
        this.filePath = filePath;
        try {
            FileInputStream file = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(file);
            sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new IllegalArgumentException("Sheet '" + sheetName + "' not found in Excel file.");
            }
            file.close(); // Close input stream after loading workbook
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getCellData(int rowNum, int colNum) {
        String cellData = "";
        try {
            Row row = sheet.getRow(rowNum);
            if (row == null) return "Row not found";

            Cell cell = row.getCell(colNum);
            if (cell == null) return "Cell not found";

            switch (cell.getCellType()) {
                case STRING:
                    cellData = cell.getStringCellValue();
                    break;
                case NUMERIC:
                    if (DateUtil.isCellDateFormatted(cell)) {
                        cellData = cell.getDateCellValue().toString();
                    } else {
                        cellData = String.valueOf(cell.getNumericCellValue());
                    }
                    break;
                case BOOLEAN:
                    cellData = String.valueOf(cell.getBooleanCellValue());
                    break;
                case FORMULA:
                    cellData = cell.getCellFormula();
                    break;
                case BLANK:
                    cellData = "";
                    break;
                default:
                    cellData = "Unsupported cell type";
            }

        } catch (Exception e) {
            e.printStackTrace();
            cellData = "Exception: " + e.getMessage();
        }
        return cellData;
    }

    public void writeCellData(int rowNum, int colNum, String data) {
        try {
            Row row = sheet.getRow(rowNum);
            if (row == null) row = sheet.createRow(rowNum);

            Cell cell = row.getCell(colNum);
            if (cell == null) cell = row.createCell(colNum);

            cell.setCellValue(data);

            FileOutputStream out = new FileOutputStream(filePath);
            workbook.write(out);
            out.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int getRowCount() {
        return sheet.getPhysicalNumberOfRows();
    }

    public int getColumnCount() {
        Row row = sheet.getRow(0);
        return (row != null) ? row.getLastCellNum() : 0;
    }

    public void closeWorkbook() {
        try {
            if (workbook != null) {
                workbook.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
