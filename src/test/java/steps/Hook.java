package steps;

import Base.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hook {
	@Before
	 public void LaunchBrowser() {
		 BaseClass.openBrowser("https://opensource-demo.orangehrmlive.com/");
	 }
	
	@After
	public void EndBrowser() {
		BaseClass.closeBrowser();
	}
}
