package day16;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import day12.newtablink;

public class writebdd {

	public static void main(String[] args) throws IOException {

		FileOutputStream file = new FileOutputStream("E:\\Automation\\mavenselenium\\Testdata\\myfile.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Data");
		XSSFRow row = sheet.createRow(0);
		row.createCell(0).setCellValue("Pnkj");
		row.createCell(1).setCellValue("See");
		row.createCell(2).setCellValue(3117);

		XSSFRow row1 = sheet.createRow(1);
		row1.createCell(0).setCellValue("Sharma");
		row1.createCell(1).setCellValue("See");
		row1.createCell(2).setCellValue(3117);

		XSSFRow row2 = sheet.createRow(2);
		row2.createCell(0).setCellValue("Pankaj");
		row2.createCell(1).setCellValue("See");
		row2.createCell(2).setCellValue(3117);

		workbook.write(file);
		workbook.close();
		file.close();
		System.out.println("File Created");
	}

}
