package crm.vtiger.contact;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateContactTest {

	
	public static void main(String[] args) throws InterruptedException{
		
		WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("http://localhost:8888/");
		
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("manager");
		driver.findElement(By.id("submitButton")).click();
		

		driver.findElement(By.linkText("Contacts")).click();

		  //  Click Create Contact (+ icon)
        driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();

        //  Enter Valid Contact Details
        driver.findElement(By.name("lastname")).sendKeys("Verma");
        driver.findElement(By.id("email")).sendKeys("jyoti@gmail.com");

        // Save Contact
        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

        //  Invalid Email Validation Test
        driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
        driver.findElement(By.name("lastname")).sendKeys("TestInvalid");
        driver.findElement(By.id("email")).sendKeys("invalidemail"); // wrong format
        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

        //  Search Contact
        driver.findElement(By.name("search_text")).sendKeys("Verma");
        driver.findElement(By.name("submit")).click();

        Thread.sleep(3000);

        // Close Browser
        driver.quit();
	
	}
}

