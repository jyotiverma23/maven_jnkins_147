package pom_pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OrgLoginPage {
	@FindBy(name="user_name")
	WebElement un;
	
	public WebElement getUn() {
		return un;
	}
	@FindBy(name="user_Password")
	WebElement pwd;
	
	public WebElement getPwd() {
		return pwd;
	}
	
	@FindBy(name="submitButton")
	WebElement loginbtn;
	
	public WebElement getLoginBtn() {
		return loginbtn;
	
	}
}
