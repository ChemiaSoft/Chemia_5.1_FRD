package com.chemia.formulation.utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExcelUtilitys {

	public WebDriver driver;
	public WebDriverWait wait;

	public ExcelUtilitys() {

	}

	public String getCellDataFromExcel(String FilePath, String SheetName, int RowNumber, int ColumnNumber) {
		String data = null;
		try {
			FileInputStream fileInput = new FileInputStream(FilePath);
			XSSFWorkbook workbook = new XSSFWorkbook(fileInput);
			Cell cell = workbook.getSheet(SheetName).getRow(RowNumber).getCell(ColumnNumber);
			if (cell.getCellType() == CellType.STRING )
				data = cell.getStringCellValue();
			else if (cell.getCellType() == CellType.NUMERIC)
				data = String.valueOf(cell.getNumericCellValue());
			workbook.close();
			return data;

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Excel file not found");
			return null;
		}

	}

	public void writeToExcel(String FilePath, String SheetName, int RowNumber, int ColumnNumber, String Data) {

		try {
			FileInputStream File = new FileInputStream(FilePath);
			XSSFWorkbook WB = new XSSFWorkbook(File);
			XSSFSheet Sheet = WB.getSheet(SheetName);

			if (Sheet == null) {
				System.out.println("Sheet " + SheetName + " Dosed Not existed. Creating the sheet");
				Sheet = WB.createSheet(SheetName);
			}

			Row row = Sheet.getRow(RowNumber);
			if (row == null) {
				System.out.println("Row Number" + RowNumber + " Does not exis in the sheet. Creating new Row");
				row = Sheet.createRow(RowNumber);
			}

			Cell cell = row.getCell(ColumnNumber);

			if (cell == null) {
				System.out.println("Cell " + cell + " Dosed Not existed. Creating the Cell");
				cell = row.createCell(ColumnNumber);
			}

			cell.setCellValue(Data);
			FileOutputStream fileout = new FileOutputStream(FilePath);
			WB.write(fileout);
			fileout.close();
			WB.close();

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Excel file not found");
		}

	}

	public void writeToExcel2(String FilePath, String SheetName, String Headar, int HeadarRow, String Data) {

		try {
			FileInputStream File = new FileInputStream(FilePath);
			XSSFWorkbook WB = new XSSFWorkbook(File);
			XSSFSheet Sheet = WB.getSheet(SheetName);

			if (Sheet == null) {
				System.out.println("Sheet " + SheetName + " Dosed Not existed. Creating the sheet");
				Sheet = WB.createSheet(SheetName);
			}

			Row headerrow = Sheet.getRow(HeadarRow);
			int DataCell = -1;

			String[] headers = new String[headerrow.getLastCellNum()];

			for (int i = 0; i < headerrow.getLastCellNum(); i++) {

				Cell headerCell = headerrow.getCell(i);

				headers[i] = headerCell.getStringCellValue();

				if (headers[i].equals(Headar)) {

					DataCell = i;
					break;
				}
			}

			int data_row = HeadarRow + 1;

			Row datarow = Sheet.getRow(data_row);
			if (datarow == null) {
				System.out.println("Row Number" + datarow + " Does not exis in the sheet. Creating new Row");
				datarow = Sheet.createRow(data_row);
			}

			Cell cell = datarow.getCell(DataCell);

			if (cell == null) {
				System.out.println("Cell " + cell + " Dosed Not existed. Creating the Cell");
				cell = datarow.createCell(DataCell);
			}

			cell.setCellValue(Data);

			FileOutputStream fileout = new FileOutputStream(FilePath);
			WB.write(fileout);
			fileout.close();
			WB.close();

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Excel file not found");
		}

	}

	public Map<String, Object> prepareRowData(String filePath, String sheetName, int headerIndex) throws IOException {

		FileInputStream fileInput = new FileInputStream(filePath);
		XSSFWorkbook workbook = new XSSFWorkbook(fileInput);
		XSSFSheet sheet = workbook.getSheet(sheetName);
		Row headerRow = sheet.getRow(headerIndex);
		if (headerRow == null) {
			System.out.println("Header row is missing in the sheet.");
		}

		// Create a map for headers and their respective values
		Map<String, Object> rowDataMap = new HashMap<>();

		// Extract header values
		String[] headers = new String[headerRow.getLastCellNum()];
		for (int i = 0; i < headerRow.getLastCellNum(); i++) {
			Cell headerCell = headerRow.getCell(i);
			headers[i] = headerCell.getStringCellValue();
		}

		// Retrieve the specified row
		Row dataRow = sheet.getRow(headerIndex + 1);
		if (dataRow == null) {
			System.out.println("Data row is missing in the sheet. creating new");
		    dataRow = sheet.createRow(headerIndex + 1);
		}


		// Map the row data to the headers
		for (int i = 0; i < headers.length; i++) {
			Cell cell = dataRow.getCell(i);
			FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
			CellValue cellValue = evaluator.evaluate(cell);
			Object value = getCellValue(cellValue);
			rowDataMap.put(headers[i], value);
		}
		workbook.close();
		return rowDataMap;
	}

	private Object getCellValue(CellValue cell) {
		if (cell == null) {
			return null; // Return null if the cell itself is null
		}
		switch (cell.getCellType()) {
		case STRING:
			return cell.getStringValue().isEmpty() ? null : cell.getStringValue();
		case NUMERIC:
			String data1 = String.valueOf(cell.getNumberValue());
			return data1.subSequence(0, data1.length() - 2);
		case BOOLEAN:
			return cell.getBooleanValue();
		default:
			return null; // Default case for unknown cell types
		}
	}

	public Map<String, String> prepareRowData2(String filePath, String sheetName, int rowIndex, int cellIndex) {
		try {
			FileInputStream fileInput = new FileInputStream(filePath);
			XSSFWorkbook workbook = new XSSFWorkbook(fileInput);
			XSSFSheet sheet = workbook.getSheet(sheetName);
			Row row = sheet.getRow(rowIndex);
			Cell cell = row.getCell(cellIndex);
			String cellContent = cell.getStringCellValue();
			Map<String, String> keyValueMap = parseCellContent(cellContent);
			keyValueMap.forEach((key, value) -> System.out.println(key + " = " + value));
			workbook.close();
			return keyValueMap;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	private static Map<String, String> parseCellContent(String cellContent) {
		Map<String, String> map = new HashMap<>();
		String[] pairs = cellContent.split("[,\n]");
		for (String pair : pairs) {
			String[] keyValue = pair.split("=");
			if (keyValue.length == 2) {
				map.put(keyValue[0].trim(), keyValue[1].trim());
			}
		}
		return map;
	}

}
