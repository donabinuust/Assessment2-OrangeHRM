package stepdefinition;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.LoginPage;

public class TC3_logout {
	
	LoginPage lp = new LoginPage(hooks.driver);
	
	@Given("user is logged in")
	public void User_is_logged_in() throws IOException {
	    try {
	    	Assert.assertFalse(lp.verifyLoginPage(), "User is in the login page");
		} catch (Exception e) {
			utilities.screenshots.takeScreenshot(hooks.driver);
			System.out.println(e.getMessage());
		}
	}
	
	@When("user clicks the logout button")
	public void user_clicks_the_logout_button() {
	    hooks.driver.findElement(By.className("oxd-userdropdown-icon")).click();
	    hooks.driver.findElement(By.linkText("Logout")).click();
	}
	
	@Then("user is logged out")
	public void user_is_logged_out() throws IOException {
		try {
			Assert.assertTrue(lp.verifyLoginPage(), "User naviagted to login page");
		} catch (Exception e) {
			utilities.screenshots.takeScreenshot(hooks.driver);
			System.out.println(e.getMessage());
		}
	}
}
