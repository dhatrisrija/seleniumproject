package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
 
@CucumberOptions(
		features = "src/test/resources/fb.feature",
		glue = "steps",
		plugin = {"pretty", "html:target/fbreport.html"}
		)
public class fbrunner extends AbstractTestNGCucumberTests  {
 
}
