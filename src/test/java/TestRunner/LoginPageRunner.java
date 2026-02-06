package TestRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = ".//Features/LoginFeature.feature",
		glue = "StepDefination",
		dryRun = false,
		monochrome = true,
		plugin = {"pretty", "html:target/cucumber-reports/htmlreport1.html"}
		)

public class LoginPageRunner {
	// this class should be empty

}
