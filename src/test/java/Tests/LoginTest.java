package Tests;


import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.LoginPage;
import Utilities.ConfigReader;

public class LoginTest extends BaseTest {
  @Test
  public void login() throws InterruptedException {
	  LoginPage login = new LoginPage(driver);
	  
	  login.EnterUserName(ConfigReader.getProperty("username"));
	  Thread.sleep(1000);
	  login.EnterPassword(ConfigReader.getProperty("password"));
	  Thread.sleep(1000);
	  login.ClickOnLoginButton();
	  Thread.sleep(4000);
	  
	  String profileName = login.userProfile().getText();
	  System.out.println("Profile Name is: "+profileName);
	  
	  String[] name = profileName.split(" ");
	  
	  for(String word: name) {
		   
		  if(word.equals(ConfigReader.getProperty("loginname"))) {
			  System.out.println("Login was Successful");
			  System.out.println("Welcome "+word+"!");
		  }
		  else {
			  System.out.println("Other User is logged in instead of "+ConfigReader.getProperty("loginname"));
		  }
	  }
	  
	  TakesScreenshot shot = ((TakesScreenshot)driver);
	  File src = shot.getScreenshotAs(OutputType.FILE);
	  String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
	  File dest = new File("./Screenshots/"+driver.getTitle()+"- "+timestamp+".png");
	  try {
		FileUtils.copyFile(src, dest);
	} catch (IOException e) {
		System.out.println(e.getMessage());
	}
  }
}
