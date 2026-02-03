package TestngProgram;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Base.BaseClass;
import Pages.Logout;


public class LogoutClass {
	
	Logout out;
	@BeforeClass
	public void start() {
		BaseClass.openBrowser("https://demoqa.com/register");
		Logout out = new Logout(BaseClass.driver);	
	}
	
	@Test
	public void logout() {
	out.logout();
	}
	
	@AfterClass
	public void end() {
		BaseClass.closeBrowser();
	}
}
