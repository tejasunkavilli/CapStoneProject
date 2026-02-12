package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = {
	      "src/test/resources/features/login.feature",
	        "src/test/resources/features/admin.feature",
             "src/test/resources/features/pim.feature",
	        "src/test/resources/features/forgotPassword.feature",
	        "src/test/resources/features/myinfo.feature",
	       "src/test/resources/features/logout.feature"
	    },
	    glue = {"stepdefinition","hooks"},
	    plugin = {"pretty"}
	)

public class TestRunner extends AbstractTestNGCucumberTests {
}