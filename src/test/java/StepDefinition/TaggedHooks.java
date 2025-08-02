package StepDefinition;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import Utilities.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TaggedHooks {
	 public static WebDriver driver;

	    @Before("@MainDetails")
	    public void setUp() {
	        WebDriverManager.chromedriver().setup();
	        driver = new ChromeDriver();
	        driver.get(ConfigReader.getProperty("parabanklink"));
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    }

	    @After("@MainDetails")
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit(); // Proper shutdown
	        }
	    }
	}