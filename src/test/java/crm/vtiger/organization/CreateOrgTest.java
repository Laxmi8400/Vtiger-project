package crm.vtiger.organization;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import generic_utility.FileUtility;

public class CreateOrgTest {
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		// We Used Generic Utility package and fileutility.java to get the data from properties file in one go
		
		FileUtility fUtil = new FileUtility();
		String URL = fUtil.getDataFromPropFile("url");
	    String USERNAME =fUtil.getDataFromPropFile("un");
	    String PASSWORD = fUtil.getDataFromPropFile("pwd");
	    
	    System.out.println(URL);
	    System.out.println(USERNAME);
	    System.out.println(PASSWORD);
	    
	    //login---------
		
		driver.get(URL);
		
		WebElement un =driver.findElement(By.name("user_name"));
		un.sendKeys(USERNAME);
		
		WebElement pwd=driver.findElement(By.name("user_password"));
		
		pwd.sendKeys(PASSWORD);
		
		WebElement loginbtn=driver.findElement(By.id("submitButton"));
		loginbtn.click();
		
		
		//Create organization-------
		
	    driver.findElement(By.linkText("Organizations")).click();
	    
	    driver.findElement(By.cssSelector("img[title='Create Organization...']")).click();
	    
	    //fill form------------
	    
	    WebElement orgField= driver.findElement(By.name("accountname"));
	    
	   // String orgName = "awp";
	    
	     String orgName = fUtil.getDataFromExcelFile("testdata", 1, 1);
	    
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
