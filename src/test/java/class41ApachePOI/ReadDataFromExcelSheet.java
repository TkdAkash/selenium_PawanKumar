package class41ApachePOI;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadDataFromExcelSheet {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\testData\\dataFile.xlsx");
		
		Workbook wb = new XSSFWorkbook(file);
		Sheet sh = wb.getSheet("sheet1");
		int totalNoOfRow = sh.getLastRowNum();
		int totalNoOfCell = sh.getRow(0).getLastCellNum();
		
		for(int r=0; r<=totalNoOfCell; r++) {
			
			Row currentRow = sh.getRow(r);
			
			for(int c=0; c<totalNoOfCell; c++) {
				
				Cell cell = currentRow.getCell(c);
				System.out.print(cell.toString()+"\t");
				
			}
			System.out.println();
		}
		wb.close();
		file.close();
		
	}

}
