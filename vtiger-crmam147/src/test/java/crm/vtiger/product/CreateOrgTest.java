package crm.vtiger.product;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateOrgTest {
	public static void main(String[] args) throws InterruptedException{
	
	WebDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	driver.get("http://localhost:8888/");
	
	driver.findElement(By.name("user_name")).sendKeys("admin");
	driver.findElement(By.name("user_password")).sendKeys("manager");
	driver.findElement(By.id("submitButton")).click();
	

	driver.findElement(By.linkText("Products")).click();
	
	 Thread.sleep(2000);

     //  Click on Create Product (+) button
    driver.findElement(By.xpath("//img[@alt='Create Product...']")).click();
     
     //  Enter Product Name
     driver.findElement(By.name("productname")).sendKeys("Laptop");

     //  Enter Sales Price
     driver.findElement(By.name("unit_price")).sendKeys("45000");

     //  Save Product
     driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

     Thread.sleep(2000);

     //Verify Product created
     String productName = driver.findElement(By.className("lvtHeaderText")).getText();
     if (productName.contains("Laptop")) {
         System.out.println("Products created successfully – Test Pass");
     } else {
         System.out.println("Products not created – Test Fail");
     }

     //  Close browser
     driver.quit();
	
}
}
