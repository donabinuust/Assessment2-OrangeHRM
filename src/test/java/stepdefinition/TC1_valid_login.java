package stepdefinition;

import java.io.IOException;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.LoginPage;

public class TC1_valid_login {
	LoginPage lp = new LoginPage(hooks.driver);
	
	@Given("User is in the login page")
	public void user_is_in_the_login_page() throws IOException {
	    try {
	    	Assert.assertTrue(lp.verifyLoginPage(), "User is in the login page");
		} catch (Exception e) {
			utilities.screenshots.takeScreenshot(hooks.driver);
			System.out.println(e.getMessage());
		}
	}
	
	@When("user enters {string} and {string}")
	public void user_enters_and(String string, String string2) {
	    lp.setUserName(string);
	    lp.setPassword(string2);
	    lp.clickLoginButton();
	}
	
	@Then("user is taken to the dashboard")
	public void user_is_taken_to_the_dashboard() throws IOException {
		try {
			Assert.assertTrue(lp.verifyDashboard(), "User navigated to dashboard");
		} catch (Exception e) {
			utilities.screenshots.takeScreenshot(hooks.driver);
			System.out.println(e.getMessage());
		}
	}
	
}
