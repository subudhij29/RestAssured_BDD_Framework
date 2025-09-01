package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/features",
        glue = {"stepDefinations","Hooks"},
        plugin = {"pretty", "html:target/cucumber.html", "json:target/jsonReports/cucumber-report.json"}

)
public class TestNGRunner extends AbstractTestNGCucumberTests {

    }
