package types_of_execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo5Test {

	@Test(groups = "smoke")
	
	public  void case5() {
		System.out.println("this is case5");
		WebDriver driver = new ChromeDriver();
		driver.quit();
	}
@Test(groups = "regration")
	
	public  void case77() {
		System.out.println("this is case55");
		WebDriver driver = new ChromeDriver();
		driver.quit();
	}

@Test(groups = "smoke")

   public  void case555() {
	 System.out.println("this is case555");
	 WebDriver driver = new ChromeDriver();
	driver.quit();
}
}
