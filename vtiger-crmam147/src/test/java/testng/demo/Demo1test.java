package testng.demo;

import org.testng.Reporter;
import org.testng.annotations.Test;



public class Demo1test {
	
	@Test
	public void case1() {
		Reporter.log("Hi");
	}

}
