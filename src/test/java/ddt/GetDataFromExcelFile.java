package ddt;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.poifs.crypt.agile.EncryptionDocument;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class GetDataFromExcelFile {
	
	public static void main(String[] args) throws IOException , EncryptedDocumentException  {
		
		//to get the data from excel file we have to create java representation object of a physical file----
		
		FileInputStream fis = new FileInputStream("./src/test/resources/testScriptData.xlsx");
		
		Workbook wb=WorkbookFactory.create(fis);
		
		//Sheet sh =wb.getSheet("testdata");
		
		//Row row =sh.getRow(1);
		
		//Cell cell =row.getCell(1);
		//String value =cell.getStringCellValue();
		
	String value1 = wb.getSheet("org").getRow(1).getCell(1).getStringCellValue();
	String value2 = wb.getSheet("org").getRow(1).getCell(1).getStringCellValue();
	String value3 = wb.getSheet("org").getRow(1).getCell(1).getStringCellValue();

	System.out.println(value1);
	System.out.println(value2);
	System.out.println(value3);
	
	
	wb.close();
		
		
		
	}

}
