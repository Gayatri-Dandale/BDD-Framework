package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features="src/test/java/allfeatureFiles",
		glue= {"stepDefination"},
		monochrome=true,
		dryRun=false,
		plugin= {"rerun: FiledScenario/GovermnetFailedScenarion.txt",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
		
		
		)
public class GovermentTestRunner extends AbstractTestNGCucumberTests {

}
