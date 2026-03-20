package testng.demo;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginSaucedemo {


	@Test (dataProvider = "getData")
	public void login(String username, String password) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.saucedemo.com/");

//		String username = "admin";
//		String password = "admin@123";
		
		new Actions(driver)
			.pause(Duration.ofSeconds(2))
			.sendKeys(username + Keys.TAB + password + Keys.ENTER)
			.build().perform();
		
		
		Thread.sleep(2000);
		driver.quit();
	}
	
	
	
	@DataProvider
	public String[][] getData() {
		String[][] cred = new String[6][2];

		cred[0][0] = "standard_user";
		cred[0][1] = "secret_sauce";

		cred[1][0] = "locked_out_user";
		cred[1][1] = "secret_sauce";

		cred[2][0] = "problem_user";
		cred[2][1] = "secret_sauce";

		cred[3][0] = "performance_glitch_user";
		cred[3][1] = "secret_sauce";

		cred[4][0] = "error_user";
		cred[4][1] = "secret_sauce";
		
		cred[5][0] = "visual_user";
		cred[5][1] = "secret_sauce";
		return cred;
	}
}
