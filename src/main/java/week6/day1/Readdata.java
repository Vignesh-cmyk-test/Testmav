package week6.day1;

import java.io.File;
import java.io.IOException;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class Readdata {
	
	
@Test
	public void readdata() throws InvalidFormatException, IOException {
		
		File excelfile = new File("./Folders/Loginscenario.xlsx");
		
		XSSFWorkbook wbook = new XSSFWorkbook(excelfile);
		
		XSSFSheet sheet = wbook.getSheet("Sheet1");
		
		//Row
		
		XSSFRow row = sheet.getRow(2);
		
		XSSFCell cell = row.getCell(0);
		
		System.out.println(cell.getStringCellValue());
		
	}

}
