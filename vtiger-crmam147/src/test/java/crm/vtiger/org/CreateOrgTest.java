package crm.vtiger.org;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateOrgTest {

	
	public static void main(String[] args) throws InterruptedException{

	WebDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	driver.get("http://localhost:8888/");
	
	//WebElement un = driver.findElement(By.name("user_name"));
	//un.sendKeys("admin");

//	WebElement un1 = driver.findElement(By.name("user_manager"));
//	un1.sendKeys("manager");
	
	// driver.findElement(By.id("submitButton")).click();
	
	driver.findElement(By.name("user_name")).sendKeys("admin");
	driver.findElement(By.name("user_password")).sendKeys("manager");
	driver.findElement(By.id("submitButton")).click();
	

	driver.findElement(By.linkText("Organizations")).click();
	driver.findElement(By.cssSelector("img[title='Create Organization...']")).click();
	
     int random =(int) (Math.random() *999);
     String orgName = "qspiders_" + random;
	WebElement orgField = driver.findElement(By.name("accountname"));
	orgField.sendKeys(orgName);
	WebElement shipAdd = driver.findElement(By.name("ship_street"));
	shipAdd.sendKeys("B-4 sector 3 noida 201301");
	driver.findElement(By.xpath("//input[contains(@value,'Save')]")).click();
	
	
	Thread.sleep(3000);
	
	String actOrgName = driver.findElement(By.id("dtlview_Organization Name")).getText();
	//boolean status = actOrgName.equals(orgName);
	
	driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")).click();
    driver.findElement(By.linkText("Sign Out")).click();

	driver.quit();
}

}
