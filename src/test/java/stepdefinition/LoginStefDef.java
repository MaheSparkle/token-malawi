package stepdefinition;

import java.io.IOException;

import basepackage.org.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageFactory.LoginPageFactory;

public class LoginStefDef {

	@Given("launch browser and load url")
	public void launch_browser_and_load_url() throws IOException {
		BaseClass.browserLaunch();
		BaseClass.Loadurl(BaseClass.readproperty("WebsiteUrl"));
	}

	@When("Provide valid username and password then hit login button")
	public void provide_valid_username_and_password_then_hit_login_button() throws IOException, Exception {
		LoginPageFactory lp=new LoginPageFactory();
		lp.username.sendKeys(BaseClass.readproperty("Username"));
		Thread.sleep(3000);
		lp.password.sendKeys(BaseClass.readproperty("Password"));
		Thread.sleep(3000);
		lp.submitbutton.click();
		Thread.sleep(3000);
		
	}

	@Then("validate that the user logged in successfully")
	public void validate_that_the_user_logged_in_successfully() {
		System.out.println("Print logged in successfully message");
	}

}
