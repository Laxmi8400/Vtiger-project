package crm.vtiger.product;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CreateProdTest {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
		//login-------
		
		
		driver.get("http://localhost:8888");
		
	WebElement un=	driver.findElement(By.name("user_name"));
	un.sendKeys("admin");
	
	WebElement pwd = driver.findElement(By.name("user_password"));
	pwd.sendKeys("manager");
	
	WebElement loginbtn = driver.findElement(By.id("submitButton"));
	loginbtn.click();
	
	//Create product--------
	driver.findElement(By.linkText("Products")).click();
	driver.findElement(By.cssSelector("img[title='Create Product...']")).click();
	
	
	
	//fill form--------
	
	WebElement prodField= driver.findElement(By.name("productname"));
	
	String prodName="ASUS Vivobook";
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
