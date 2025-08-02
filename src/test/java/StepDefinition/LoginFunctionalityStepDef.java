package StepDefinition;

import static StepDefinition.Hook.driver;

import Pages.LoginPagePara;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginFunctionalityStepDef {
	 LoginPagePara login = new LoginPagePara(driver);
	
	@Given("User is on Para bank login page")
	public void user_is_on_para_bank_login_page() {
	    System.out.println("User is on Para bank login page");
	}

	@When("User enters the {string} and {string} credentials")
	public void user_enters_the_and_credentials(String user, String pass) throws InterruptedException {
		login.EnterUserName(user);
		login.EnterPassword(pass);
		login.ClickOnLoginButton();
		Thread.sleep(2000);
		
		if(login.errorMessage().isDisplayed()) {
			System.out.println(login.errorMessage().getText());
		}
	}

	@Then("User checks for the title of the page")
	public void user_checks_for_the_title_of_the_page() {
		login.verifyPageTitle();
	}

	@Then("User logs out from the application")
	public void user_logs_out_from_the_application() {
		login.ClickOnLogoutButton();
	}

}
