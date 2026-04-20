package crm.vtiger.product;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import generic_utility.FileUtility;

public class CreateProdTest {
	public static void main(String[] args) throws InterruptedException, IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
		// We used Generic Utility package and used fileutility.java to get the data from properties file in one go ----
		 
		FileUtility fUtil = new FileUtility();
		String URL =fUtil.getDataFromPropFile("url");
		
		String USERNAME = fUtil.getDataFromPropFile("un");
		
		String PASSWORD = fUtil.getDataFromPropFile("pwd");
		
		System.out.println(URL);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);
		
		//login-------
		
		
		driver.get(URL);
		
	WebElement un=	driver.findElement(By.name("user_name"));
	un.sendKeys(USERNAME);
	
	WebElement pwd = driver.findElement(By.name("user_password"));
	pwd.sendKeys(PASSWORD);
	
	WebElement loginbtn = driver.findElement(By.id("submitButton"));
	loginbtn.click();
	
	//Create product--------
	driver.findElement(By.linkText("Products")).click();
	driver.findElement(By.cssSelector("img[title='Create Product...']")).click();
	
	
	
	//fill form--------
	
	WebElement prodField= driver.findElement(By.name("productname"));
	
	//String prodName="ASUS Vivobook";
	//prodField.sendKeys(prodName);
	
	// LOAD DATA FROM EXCEL SHEET FOR PRODUCTNAME----
	
	String prodName =fUtil.getDataFromExcelFile("testdata",2,2);
	prodField.sendKeys(prodName);
	
	
	driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();
	
	
	
	
	//Verify product---------
	
	
	String actProdName=driver.findElement(By.id("dtlview_Product Name")).getText();
	
	if(actProdName.equals(prodName)) {
		System.out.println("Product created successfully.......");
	} else {
		System.out.println("Better luck next time !!!!");
	}
		
	WebElement hover =	driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
	Actions act = new Actions(driver);
	act.moveToElement(hover).build().perform();
	
	
	driver.findElement(By.linkText("Sign Out")).click();
	
	
	
	//browser close-------
	
	
	Thread.sleep(3000);
	driver.quit();
		
		
		
		
		
	
	
	
		
	}

}
