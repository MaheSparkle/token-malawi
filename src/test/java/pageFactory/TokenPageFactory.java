package pageFactory;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import basepackage.org.BaseClass;
import pageFactory.TokenPageFactory;

public class TokenPageFactory extends BaseClass {

	public TokenPageFactory() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//*[text()='Token']")
	public WebElement tokenbutton;

//	@FindBy(xpath="//*[text()='Online']")
//	public WebElement online;

	@FindBy(name = "userId")
	public WebElement EnterOfflineARNNumber;

	@FindBy(name = "applicationType")
	public WebElement applicationType;

	@FindBy(name = "serviceType")
	public WebElement serviceType;
	
	//*[@type='submit']
	
	@FindBy(xpath = "//*[@type='submit']")
	public WebElement createTokenButton;
	
	@FindBy(xpath = "(//*[@type='button'])[3]")
	public WebElement printslip;
	
	
}
