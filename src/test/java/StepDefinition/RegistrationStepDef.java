package StepDefinition;

import static StepDefinition.Hook.driver;

import Pages.RegistrationPage;
import Utilities.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegistrationStepDef {

	RegistrationPage reg = new RegistrationPage(driver);
	

	@Given("The user opens the Para Bank application and clicks on register button")
	public void the_user_opens_the_para_bank_application_and_clicks_on_register_button() throws InterruptedException {
		System.out.println("Application is opened");

		reg.clickOnRegisterButtonOnLoginPage();
		Thread.sleep(2000);
	}

	@When("The user enters all required details")
	public void the_user_enters_all_required_details() throws InterruptedException {

		reg.enterFirstName(ConfigReader.getProperty("fname"));
		reg.enterLastName(ConfigReader.getProperty("lname"));
		reg.enterStreetName(ConfigReader.getProperty("street"));
		reg.enterCityName(ConfigReader.getProperty("city"));
		reg.enterStateName(ConfigReader.getProperty("state"));
		reg.enterZipCode(ConfigReader.getProperty("zipcode"));
		reg.enterPhoneNumber(ConfigReader.getProperty("phone"));
		reg.enterSsnNumber(ConfigReader.getProperty("ssn"));
		reg.enterUserName(ConfigReader.getProperty("username"));
		reg.enterPassword(ConfigReader.getProperty("password"));
		reg.enterConfirmPassword(ConfigReader.getProperty("password"));
		Thread.sleep(2000);
		reg.clickOnRegisterButton();

	}

	@Then("The user should see a successful registration message")
	public void the_user_should_see_a_successful_registration_message() throws InterruptedException {
		reg.verifySuccessMessage();
		Thread.sleep(4000);
	}
}
