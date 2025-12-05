package stepdefinition;

import java.io.IOException;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import pageobjects.LoginPage;

public class TC2_invalid_login {
	LoginPage lp = new LoginPage(hooks.driver);

	@Then("user is unable to log in")
	public void user_is_unable_to_log_in() throws IOException {
		try {
			Assert.assertFalse(lp.verifyDashboard(), "User is not logged in");
		} catch (Exception e) {
			utilities.screenshots.takeScreenshot(hooks.driver);
			System.out.println(e.getMessage());
		}
	}
}
