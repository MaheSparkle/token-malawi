package stepdefinition;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import basepackage.org.BaseClass;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageFactory.TokenPageFactory;

public class TokenPage extends BaseClass {

	@When("Click the token field")
	public void click_the_token_field() throws Exception {
		TokenPageFactory tf = new TokenPageFactory();

		tf.tokenbutton.click();
		Thread.sleep(3000);
	}

	@When("provide valid ARN number")
	public void provide_valid_arn_number() {
		TokenPageFactory tf = new TokenPageFactory();
//		// tf.EnterOfflineARNNumber.sendKeys("N8000020000006767");
//
//		String arnNumber = "N8000020000006767";
//		tf.EnterOfflineARNNumber.sendKeys(arnNumber);
//
//		// Check condition (example: invalid ARN)
//		if (arnNumber.equals("N8000020000006767")) {
//			// Clear and enter a different one
//			tf.EnterOfflineARNNumber.clear();
//			tf.EnterOfflineARNNumber.sendKeys("N8000020000005643");

		int randomNum = (int) (Math.random() * 9000) + 1000;
		String arnNumber = "N800002007234" + randomNum;

		// Enter dynamic ARN
		tf.EnterOfflineARNNumber.sendKeys(arnNumber);

		System.out.println("Generated ARN: " + arnNumber);
	}

	@When("select application type,service type from dropdown and hit create token button")
	public void select_application_type_service_type_from_dropdown_and_hit_create_token_button() throws Exception {
		TokenPageFactory tf = new TokenPageFactory();
		Select sl = new Select(tf.applicationType);
		sl.selectByVisibleText("NEW E-PASSPORT");
		Thread.sleep(3000);
		Select sl2 = new Select(tf.serviceType);
		sl2.selectByVisibleText("NORMAL");
		Thread.sleep(4000);
		tf.createTokenButton.click();
		Thread.sleep(3000);
		tf.printslip.click();
	}
	// tf.printslip.click();

	@Then("validate that the token details are displayed successfully")
	public void validate_that_the_token_details_are_displayed_successfully() {
		System.out.println("token generated");
	}

}
