package day16;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.formula.functions.Rows;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.xmlbeans.impl.xb.xsdschema.TotalDigitsDocument.TotalDigits;

import day12.newtablink;

public class datadriventesting {

	public static void main(String[] args) throws IOException {
		// Excel - workbook-sheet-row-cell
		FileInputStream file = new FileInputStream("E:\\Automation\\mavenselenium\\Testdata\\Book1.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		int row = sheet.getLastRowNum();
		int cells = sheet.getRow(1).getLastCellNum();
		System.out.println("Total Rows = " + row);
		System.out.println("Total cells = " + cells);
for(int r =0;r<=row;r++) {
	XSSFRow cureentRow=  sheet.getRow(r);
	for(int c =0;c<cells;c++) {
	XSSFCell cell=	cureentRow.getCell(c);
	System.out.print(cell.toString()+"\t");
	}
	System.err.println();
	workbook.close();
	file.close();
}
	
	
	
	
	
	
	
	}

}
