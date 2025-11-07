package day16;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import day12.newtablink;

public class createsheetdynamically {

	public static void main(String[] args) throws IOException {
		FileOutputStream file = new FileOutputStream("E:\\Automation\\mavenselenium\\Testdata\\myfile2.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("DynamicData");
		Scanner sc = new Scanner(System.in);
		System.out.println("How manay rows do you want?");
		int noofrow= sc.nextInt();
		System.out.println("How manay cells do you want?");
		int noofcell= sc.nextInt();
		for(int r=0;r<=noofrow;r++) {
			XSSFRow currentRow = sheet.createRow(r);
			for(int c=0;c<=noofcell;c++) {
				XSSFCell currentcell = currentRow.createCell(c);
				currentcell.setCellValue(sc.next());
			}
		}
		workbook.write(file);
		workbook.close();
		file.close();
		System.out.println("File Created");
	}



	}


