package pageFactory;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import basepackage.org.BaseClass;

public class LoginPageFactory extends BaseClass {
	
	public LoginPageFactory() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (name="username")
	public WebElement username;
	
	

	@FindBy (name="password")
	public WebElement password;
	
	@FindBy (xpath="//*[@type='submit']")
	public WebElement submitbutton;

	
	
}
