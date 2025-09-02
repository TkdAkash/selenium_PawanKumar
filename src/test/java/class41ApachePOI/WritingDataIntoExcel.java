package class41ApachePOI;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDataIntoExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		/*
		 * FileOutputStream file = new
		 * FileOutputStream(System.getProperty("user.dir")+"\\testData\\myFile.xlsx");
		 * 
		 * Workbook wb = new XSSFWorkbook(); Sheet sh = wb.createSheet("Sheet2"); Row
		 * row1 = sh.createRow(0); row1.createCell(0).setCellValue("Akash");
		 * row1.createCell(1).setCellValue(19);
		 * 
		 * Row row2 = sh.createRow(1); row1.createCell(0).setCellValue("Akash");
		 * row1.createCell(1).setCellValue(19);
		 * 
		 * wb.write(file); wb.close(); file.close();
		 * 
		 * 
		 */

//		Enter dynamiv value

		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir") + "\\testData\\myFile1.xlsx");

		Workbook wb = new XSSFWorkbook();
		Sheet sh = wb.createSheet("Sheet2");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number of Rows: ");
		int rows = sc.nextInt();
		
		System.out.println("Enter number of Columns: ");
		int cloumns = sc.nextInt();
				
		for(int r=0; r<=rows;r++) {
			
			Row currentRow = sh.createRow(r);
			
			for(int c=0; c<cloumns ;c++) {
				
				Cell currentCell = currentRow.createCell(c);
				currentCell.setCellValue(sc.next());
			}
			
		}
		
		wb.write(file);
		wb.close();
		file.close();
		
	}

}
