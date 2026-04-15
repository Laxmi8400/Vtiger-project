package crm.vtiger.sales;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateSalesTest {
	public static void main(String[] args) {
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
		
		driver.findElement(By.cssSelector(""))
		
		
	}

}
