package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage {

	WebDriver driver;

	public RegistrationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//*[@id='loginPanel']/p[2]/a")
	WebElement registerButton;

	@FindBy(id = "customer.firstName")
	WebElement firstName;

	@FindBy(id = "customer.lastName")
	WebElement lastName;

	@FindBy(id = "customer.address.street")
	WebElement adressStreet;

	@FindBy(id = "customer.address.city")
	WebElement city;

	@FindBy(id = "customer.address.state")
	WebElement state;

	@FindBy(id = "customer.address.zipCode")
	WebElement zipCode;

	@FindBy(id = "customer.phoneNumber")
	WebElement phoneNumber;

	@FindBy(id = "customer.ssn")
	WebElement ssn;

	@FindBy(id = "customer.username")
	WebElement userName;

	@FindBy(id = "customer.password")
	WebElement password;

	@FindBy(id = "repeatedPassword")
	WebElement confirmPassword;

	@FindBy(xpath = "//*[@value='Register']")
	WebElement registerButtonFinal;
	
	@FindBy(xpath = "//*[@id='rightPanel']/h1")
	WebElement welcomeMessage;
	
	@FindBy(xpath = "//*[@id=\"rightPanel\"]/p")
	WebElement successMessage;

	public void clickOnRegisterButtonOnLoginPage() {
		registerButton.click();
	}
	
	public void enterFirstName(String fname) {
		firstName.sendKeys(fname);
	}
	
	public void enterLastName(String lname) {
		lastName.sendKeys(lname);
	}
	
	public void enterStreetName(String street) {
		adressStreet.sendKeys(street);
	}
	
	public void enterCityName(String City) {
		city.sendKeys(City);
	}
	
	public void enterStateName(String stat) {
		state.sendKeys(stat);
	}
	
	public void enterZipCode(String zip) {
		zipCode.sendKeys(zip);
	}
	
	public void enterPhoneNumber(String phone) {
		phoneNumber.sendKeys(phone);
	}
	
	public void enterSsnNumber(String ss) {
		ssn.sendKeys(ss);
	}
	
	public void enterUserName(String user) {
		userName.sendKeys(user);
	}
	
	public void enterPassword(String pass) {
		password.sendKeys(pass);
	}
	
	public void enterConfirmPassword(String confirm) {
		confirmPassword.sendKeys(confirm);
	}
	
	public void clickOnRegisterButton() {
		registerButtonFinal.click();
	}
	
	public void verifySuccessMessage() {
		System.out.println("Success Message1: "+ welcomeMessage.getText());
		System.out.println("Success Message2: "+ successMessage.getText());
	}
}
