package utils;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtilis {

	public static Object[][] readExcelData(String filepath) {
		Object[][] data = null;

		try {
			FileInputStream fileInputStream = new FileInputStream("C:\\Users\\Lenovo\\eclipse-workspace\\LeaveSystem\\target\\TestData\\EmployeeData.xlsx");
			XSSFWorkbook workbook = new XSSFWorkbook(filepath);
			XSSFSheet sheet = workbook.getSheetAt(0);
			int rowCount = sheet.getPhysicalNumberOfRows();

			XSSFRow firstRow = sheet.getRow(0);
			int colCount = firstRow.getLastCellNum();
			data = new Object[rowCount - 1][colCount];
			for (int i = 1; i < rowCount; i++) {
				XSSFRow row = sheet.getRow(i);
				for (int j = 0; j < colCount; j++) {

					XSSFCell cell = row.getCell(j);
					if (cell != null) {
						data[i - 1][j] = cell.toString();
					} else {
						data[i - 1][j] = "";
					}
				}
			}
			workbook.close();
			fileInputStream.close();
		} catch (IOException e) {
			// TODO: handle exception
			System.out.println("Error reading excel file :" + e.getMessage());
		}
		return data;
	}
}
