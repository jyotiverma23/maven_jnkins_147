package pom_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class OrgVerifyOrgPage {
	public OrgVerifyOrgPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
}

