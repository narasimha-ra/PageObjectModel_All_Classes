package StepDefinition;

import static StepDefinition.Hook.driver;

import Pages.LoginPagePara;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TagsStepDef {
	
	LoginPagePara login = new LoginPagePara(driver);
	
	@Given("user is on Para bank login page")
	public void user_is_on_para_bank_login_page() {
		System.out.println("Para Bank Application is opened and user is on login page");
	}

	@When("user enters the login credentials")
	public void user_enters_the_login_credentials() throws InterruptedException {
		login.EnterUserName("abc");
		login.EnterPassword("abc@1234");
		login.ClickOnLoginButton();
		Thread.sleep(2000);
	}

	@Then("user veriffies the title of the page")
	public void user_veriffies_the_title_of_the_page() {
		login.verifyPageTitle();
	}
	
	@Then("user veriffies the header of the page")
	public void user_veriffies_the_header_of_the_page() {
		login.VerifyMainHeader();

	}
}
