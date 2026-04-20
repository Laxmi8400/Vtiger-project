package crm.vtiger.opportunity;

import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import generic_utility.FileUtility;

public class CreateOpportunityTest {
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		//We Used Generic Utility Package and Used Fileutility.java to get the data from Properties File in one way
		
		FileUtility fUtil = new FileUtility();
		
		String URL=fUtil.getDataFromPropFile("url");
		String USERNAME = fUtil.getDataFromPropFile("un");
		String PASSWORD =fUtil.getDataFromPropFile("pwd");
		
		System.out.println(URL);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);
		
		
		driver.get(URL);
		
		//login
		
		WebElement un = driver.findElement(By.name("user_name"));
		un.sendKeys(USERNAME);
		
		WebElement pwd = driver.findElement(By.name("user_password"));
		pwd.sendKeys(PASSWORD);
		
		WebElement loginbtn = driver.findElement(By.id("submitButton"));
		loginbtn.click();
		
		//Click Opportunities--------
		driver.findElement(By.linkText("Opportunities")).click();
		
		//Create Opportunity-------
		driver.findElement(By.cssSelector("img[title='Create Opportunity...']")).click();
		
		
		
		//fill form--------
		
		WebElement oppField= driver.findElement(By.name("potentialname"));
		
		//Store the String Opportunity name-------
		
		 //String oppName ="vtiger -2000 units";
		
		String oppName = fUtil.getDataFromExcelFile("testdata",1 , 1);
		 oppField.sendKeys(oppName);
		 
		 //Need to change window to select organization from lookup(+)sign window-------
		 
		String parentWindow = driver.getWindowHandle();
		
		 WebElement relatedTo=driver.findElement(By.cssSelector("img[title='Select']"));
		 relatedTo.click();
		 
		 // window Switching logic-----
		 Set<String> allWindows = driver.getWindowHandles();	 
		 for(String i : allWindows) {
			 
			 driver.switchTo().window(i);
		 }
		 
		 
		 for(String windowHandle:allWindows) {
		     if(!windowHandle.equals(parentWindow)) {
		    	 driver.switchTo().window(windowHandle);
		    	 break;
		     }
		 }
		 
		 //Intract In popup-------
		 String relatedTo1 = fUtil.getDataFromExcelFile("testdata", 1, 2);
		 
		 driver.findElement(By.linkText(relatedTo1)).click();
		 
		 
		 Thread.sleep(3000);
		 
		 //Switch back to parent window -------
		 driver.switchTo().window(parentWindow);
		 
		 
		 
		 // select sales Stage from dropdown(using select class)------
		 
		 WebElement salesStage = driver.findElement(By.name("sales_stage"));
		 
		// Select sel= new Select(salesStage);
		 
		 String stage = fUtil.getDataFromExcelFile("testdata", 2, 3);
		 
		 Select sel = new Select(salesStage);
		 
		 sel.selectByValue(stage);
		
		 //Click on save button-----------
	
		 driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();
		 
		 //verify opportunity------
		 
		 String actOppName =driver.findElement(By.id("dtlview_Opportunity Name")).getText();
		 
		 if(actOppName.equals(oppName)) {
			 System.out.println("Opportunity created successfully !!!");
		 } else {
			 System.out.println("Better luck next time.....!!!");
		 }
		 
		 //logout -------
		WebElement profileIcon = driver.findElement(By.cssSelector("img[src = 'themes/softed/images/user.PNG']"));
		          profileIcon.click();
		          
		          driver.findElement(By.linkText("Sign Out")).click();
	
		 // close the browser----------
		 Thread.sleep(3000);
		 
		 driver.quit();

		
	
		
		
		
		
	}

}
