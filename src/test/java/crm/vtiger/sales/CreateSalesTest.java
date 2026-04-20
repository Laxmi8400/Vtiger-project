package crm.vtiger.sales;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CreateSalesTest {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("http://localhost:8888");
		
		//login
		
		WebElement un = driver.findElement(By.name("user_name"));
		un.sendKeys("admin");
		
		WebElement pwd = driver.findElement(By.name("user_password"));
		pwd.sendKeys("manager");
		
		WebElement loginbtn = driver.findElement(By.id("submitButton"));
		loginbtn.click();
		
		// Click More for Sales-------------
		
		driver.findElement(By.linkText("More")).click();
		
		driver.findElement(By.linkText("Sales Order")).click();
		
		//Create sales Order-------
		
		driver.findElement(By.cssSelector("img[alt ='Create Sales Order...']")).click();
		
		// fill form-----
		WebElement salesField = driver.findElement(By.name("subject"));
		
		FileInputStream fis1 = new FileInputStream("./src/test/resources/testScriptData.xlsx");
		
		// Get the Access of Workbook
		Workbook wb =WorkbookFactory.create(fis1);
		
		//Get access of sheet
		Sheet sh =  wb.getSheet("testdata");
		
		// Get access of Row
		Row row =sh.getRow(2);
		
		// Get access of cell
		Cell cell =row.getCell(5);
		
		// Get the data
String value1 = cell.getStringCellValue();

System.out.println(value1);

// To close the workbook
wb.close();

String salesName = value1;
salesField.sendKeys(salesName);

// To select specific Value from status
WebElement status = driver.findElement(By.name("sostatus"));

FileInputStream fis2 = new FileInputStream("/src/test/resources/testScriptData.xlsx");

//Get access of Workbook
Workbook wb2 =WorkbookFactory.create(fis2);

//Get access of Sheet
Sheet sh2 =wb.getSheet("testdata");

// Get access of row
Row row2 = sh.getRow(1);

// Get access of cell
Cell cell2=row.getCell(6);

// Get the data
String value2 =cell2.getStringCellValue();

System.out.println(value2);

// to close workbook

wb2.close();

Select sel = new Select(status);

sel.selectByValue(value2);

// Assigned to radio Button 

driver.findElement(By.xpath("// input[@type = 'radio'][1]"));

//Change window and click

String parentWindow = driver.getWindowHandle();

// WebElement relatedField  = driver.findElement(By.cssSelector("img[alt ='Select']"));

WebElement relatedField = driver.findElement(By.xpath("//img[@src='themes/softed/images/select.gif' and contains(@onclick, 'window.open')]"));
relatedField.click();
		
		
		
		
		
	}

}
