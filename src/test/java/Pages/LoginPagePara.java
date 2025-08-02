package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;


public class LoginPagePara {
WebDriver driver;
	
	public LoginPagePara(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//*[@name='username']")
	WebElement username;
	
	@FindBy(xpath = "//*[@name='password']")
	WebElement password;
	
	@FindBy(xpath = "//*[@type='submit']")
	WebElement loginButton;
	
	@FindBy(linkText = "Log Out")
	WebElement logout;
	
	@FindBy(xpath = "//*[@id='rightPanel']/p")
	WebElement errorMessage;
	
	@FindBy(xpath = "//*[@id=\"topPanel\"]/p")
	WebElement mainHeader;
	
	public void EnterUserName(String user) {
		username.sendKeys(user);
	}
	
	public void EnterPassword(String pass) {
		password.sendKeys(pass);
	}
	
	public void ClickOnLoginButton() {
		loginButton.click();
	}
	
	public void ClickOnLogoutButton() {
		logout.click();
	}
    
	public void verifyPageTitle() {
		System.out.println("Title of the Page is: "+driver.getTitle());
		Assert.assertEquals(driver.getTitle(), "ParaBank | Error");
	}
	
	public void VerifyErrorMessage() {
		System.out.println("Login is unsuccessfull: "+errorMessage.getText());
	}
	
	public void VerifyMainHeader() {
		System.out.println("Main Header Name is: "+mainHeader.getText());
	}
	
	public WebElement errorMessage() {
		return errorMessage;
	}
}
