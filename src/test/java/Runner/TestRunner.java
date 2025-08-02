package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources/Features/Background.feature", // or whatever your feature file is named
		glue = { "StepDefinition" }, 
		plugin = { "pretty","html:target/cucumber-html-report.html","json:target/cucumber-report.json","com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" },
		// tags = "@MainDetails or @Title" --> OR Operator - to run the scenarios which is having any one of the tag
		// tags = "@MainDetails and @Header" --> AND Operator - to run the scenarios which is having both tags
        tags = "@Title", // "not @tagname" --> to skip or exclude the tag
        monochrome = true
        )
public class TestRunner extends AbstractTestNGCucumberTests {
}
