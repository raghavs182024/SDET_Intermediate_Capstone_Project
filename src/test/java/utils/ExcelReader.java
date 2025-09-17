package utils;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelReader {

	public static Object[][] getStockSymbols(String filePath, String sheetName) {
	    List<Object[]> dataList = new ArrayList<>();

	    try (FileInputStream fis = new FileInputStream(filePath);
	         Workbook workbook = new XSSFWorkbook(fis)) {

	        Sheet sheet = workbook.getSheet(sheetName);
	        Iterator<Row> rows = sheet.iterator();
	        rows.next();

	        while (rows.hasNext()) {
	            Row row = rows.next();
	            String stockName = row.getCell(0).getStringCellValue().trim();
	            dataList.add(new Object[]{stockName});
	        }

	    } catch (Exception e) {
	        throw new RuntimeException("Failed to read Excel file: " + e.getMessage(), e);
	    }

	    return dataList.toArray(new Object[0][]);
	}

}