package TestngProgram;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Base.BaseClass;
import Pages.LoginPage;

public class LoginClass {
	LoginPage lp;
	
	@BeforeClass
	public void start() {
	BaseClass.openBrowser("https://demoqa.com/login");
	lp = new LoginPage(BaseClass.driver);
	}
	
	@Test
	public void login() throws InterruptedException {
	lp.enterUser();
	lp.enterPassword();
	lp.clickLogin();
	Thread.sleep(2000);
	}
	
	@AfterClass
	public void end() {
		BaseClass.closeBrowser();
	}
}
