package testRunners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
//import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/Features/SauceDemo_Checkout.feature",
        glue = "StepDefinition",
        dryRun = false,
        monochrome = true,
        plugin = {
                "pretty",
                "html:target/cucumber-reports/report.html",   //Cucumber HTML Report
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"  //Extent Report
        }
        
)
public class TestRunner extends AbstractTestNGCucumberTests {

	/* This class will be empty */
}