package crm.vtiger.opportunity;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CreateOpportunityTest {
	public static void main(String[] args) throws InterruptedException {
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
		
		//Click Opportunities--------
		driver.findElement(By.linkText("Opportunities")).click();
		
		//Create Opportunity-------
		driver.findElement(By.cssSelector("img[title='Create Opportunity...']")).click();
		
		
		
		//fill form--------
		
		WebElement oppField= driver.findElement(By.name("potentialname"));
		
		//Store the String Opportunity name-------
		
		 String oppName ="vtiger -2000 units";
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
		 
		 
		WebElement oppRel= driver.findElement(By.linkText("awp"));
		 oppRel.click();
		 
		 Thread.sleep(3000);
		 
		 //Switch back to parent window -------
		 driver.switchTo().window(parentWindow);
		 
		 
		 
		 // select sales Stage from dropdown(using select class)------
		 
		 WebElement salesStage = driver.findElement(By.name("sales_stage"));
		 
		 Select sel= new Select(salesStage);
		 sel.selectByValue("Qualification");
		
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
