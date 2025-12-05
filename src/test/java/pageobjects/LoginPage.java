package pageobjects;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	public WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public boolean verifyLoginPage() {
		String actValue = driver.findElement(By.className("orangehrm-login-title")).getText();
		String expValue = "Login";
		return actValue.equals(expValue);
	}
	
	public void setUserName(String username) {
		driver.findElement(By.name("username")).sendKeys(username);
	}
	
	public void setPassword(String password) {
		driver.findElement(By.name("password")).sendKeys(password);
	}
	
	public void clickLoginButton() {
		driver.findElement(By.className("orangehrm-login-button")).click();
	}
	
	public boolean verifyDashboard() {
		String actUrl = driver.getCurrentUrl();
		String expUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		return actUrl.equals(expUrl);
	}
	
}
