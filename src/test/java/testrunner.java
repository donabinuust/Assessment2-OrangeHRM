import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="features", glue= {"stepdefinition"}, plugin = {"pretty", "html:target/cucumber-reports"}, monochrome = true)
public class testrunner extends AbstractTestNGCucumberTests {

}
