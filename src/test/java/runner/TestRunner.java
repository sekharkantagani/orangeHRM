package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources",
        glue = "stepdefinitions",
        dryRun = false,
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

}