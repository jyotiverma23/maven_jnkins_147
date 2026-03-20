package crm.vtiger.email;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateEmailTest {

	
	public static void main(String[] args) throws InterruptedException{

		WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("http://localhost:8888/");
		
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("manager");
		driver.findElement(By.id("submitButton")).click();
		

		driver.findElement(By.linkText("Email")).click();
		
		 

		  
		// Click on Compose
		  driver.findElement(By.linkText("Compose")).click();

		  // Switch to iframe
		  driver.switchTo().frame("ComposeView");
	        // Enter recipient email (To field)
	        WebElement toField = driver.findElement(By.id("parent_id"));
	        toField.sendKeys("Mary Smith<mary_smith@company.com>");

	        //Enter subject
	        driver.findElement(By.name("subject"))
	              .sendKeys("For downloading vTiger application");

	  //      Click on Save and Send button
	        driver.findElement(By.xpath("//input[@value='Send']")).click();

	        Thread.sleep(3000);

	        // Verification (Notification popup)
	        String pageSource = driver.getPageSource();
	        if (pageSource.contains("Message sent")) {
	            System.out.println("PASS : Email sent successfully");
	        } else {
	            System.out.println("FAIL : Email not sent");
	        }

	        //Logout
	        driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")).click();
	        driver.findElement(By.linkText("Sign Out")).click();

	        // Close browser
	        driver.quit();
		
		
}
}