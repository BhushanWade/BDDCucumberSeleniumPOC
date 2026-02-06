package StepDefination;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import PageObject.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;

public class LoginStepDef {
	
	WebDriver driver;
	LoginPage loginpg;

	@Given("User Launch Chrome Browser")
	public void user_launch_chrome_browser() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		loginpg = new LoginPage(driver);

	}

	@When("User open URL {string}")
	public void user_open_url(String url) {
		driver.get(url);

	}

	@When("User enter valid email as {string} and User enter valid password as {string}")
	public void user_enter_valid_email_as_and_user_enter_valid_password_as(String emailadd, String pwd) {
		loginpg.enterEmail(emailadd);
		loginpg.enterPassword(pwd);
	}

	@When("User click on Login button")
	public void user_click_on_login_button() {
		loginpg.clickonLoginBtn();

	}

	@Then("Page Title should be {string}")
	public void page_title_should_be(String expTitle) {
		String actTitle = driver.getTitle();
		if (actTitle.equals(expTitle)) {
			Assert.assertTrue(true);
		} else {
			Assert.assertTrue(false);
		}
		
	}

	@When("User click on Logout link")
	public void user_click_on_logout_link() {
		loginpg.clickonLogoutlink();

	}

	@Then("Close the Browser")
	public void close_the_browser() {
		driver.quit();
	}

}
