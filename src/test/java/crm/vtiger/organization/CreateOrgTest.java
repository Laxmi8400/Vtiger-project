package crm.vtiger.organization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateOrgTest {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		//login---------
		
		driver.get("http://localhost:8888");
		
		WebElement un =driver.findElement(By.name("user_name"));
		un.sendKeys("admin");
		
		WebElement pwd=driver.findElement(By.name("user_password"));
		
		pwd.sendKeys("manager");
		
		WebElement loginbtn=driver.findElement(By.id("submitButton"));
		loginbtn.click();
		
		
		//Create organization-------
		
	    driver.findElement(By.linkText("Organizations")).click();
	    
	    driver.findElement(By.cssSelector("img[title='Create Organization...']")).click();
	    
	    //fill form------------
	    
	    WebElement orgField= driver.findElement(By.name("accountname"));
	    
	    String orgName = "awp";
	    orgField.sendKeys(orgName);
	    
	    driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();
	    
	    //Verify product------
	    
	    String actOrgName = driver.findElement(By.id("dtlview_Organization Name")).getText();
	    
	    
	    if(actOrgName.equals(orgName)) {
	    	System.out.println("Organization created successfullyy !!!!");
	    } else {
	    	System.out.println("Better luck next time.....Dingeshhh");
	    }
	    
	    
	    // logout------
	    
	    WebElement profileIcon = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
	    profileIcon.click();
	    
	    driver.findElement(By.linkText("Sign Out")).click();
	    
	    // browser close------
	    
	    Thread.sleep(3000);
	    driver.quit();
		
	}

}
