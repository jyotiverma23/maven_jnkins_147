package pom_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class OrgVerifyContactPage {
	public OrgVerifyContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
}
