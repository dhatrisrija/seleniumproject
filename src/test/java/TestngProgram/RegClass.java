package TestngProgram;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Base.BaseClass;
import Pages.RegisterPage;

public class RegClass {
	
	RegisterPage rp;
	@BeforeClass
	public void start() {
		BaseClass.openBrowser("https://demoqa.com/register");
		RegisterPage rp = new RegisterPage(BaseClass.driver);	
	}
	
	@Test
	public void Register() {
		rp.fistName();
		rp.lastName();
		rp.enterUser();
		rp.enterPassword();
		rp.clickRegister();	
	}
	
	@AfterClass
	public void end() {
		BaseClass.closeBrowser();
	}
}
