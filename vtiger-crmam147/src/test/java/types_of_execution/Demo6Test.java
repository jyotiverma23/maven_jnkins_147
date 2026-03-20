package types_of_execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo6Test {

	@Test(groups = "smoke")
	
	public  void case6() {
		System.out.println("this is case6");
		WebDriver driver = new ChromeDriver();
		driver.quit();
	}
@Test(groups = "regration")
	
	public  void case66() {
		System.out.println("this is case66");
		WebDriver driver = new ChromeDriver();
		driver.quit();
	}

@Test(groups = "smoke")

   public  void case666() {
	 System.out.println("this is case666");
	 WebDriver driver = new ChromeDriver();
	driver.quit();
}
}
