package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//*[@name='username']")
	WebElement username;
	
	@FindBy(xpath = "//*[@name='password']")
	WebElement password;
	
	@FindBy(xpath = "//*[@type='submit']")
	WebElement loginButton;
	
	@FindBy(xpath = "(//*[@id='app']//descendant::p)[1]")
	WebElement userprofile;
	
	public void EnterUserName(String user) {
		username.sendKeys(user);
	}
	
	public void EnterPassword(String pass) {
		password.sendKeys(pass);
	}
	
	public void ClickOnLoginButton() {
		loginButton.click();
	}
	
	public WebElement userProfile() {
		return userprofile;
	}
  
}
