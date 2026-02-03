package Test;

import Base.BaseClass;
import Pages.LoginPage;
import Pages.Logout;
import Pages.RegisterPage;

public class MainTest {
	public static void main(String[]args) throws InterruptedException
	{
		BaseClass.openBrowser("https://demoqa.com/login");
		LoginPage lp = new LoginPage(BaseClass.driver);
		lp.enterUser();
		lp.enterPassword();
		lp.clickLogin();
		Thread.sleep(2000);
		
		
		BaseClass.openBrowser("https://demoqa.com/register");
		RegisterPage rp = new RegisterPage(BaseClass.driver);
		rp.fistName();
		rp.lastName();
		rp.enterUser();
		rp.enterPassword();
		rp.clickRegister();
		
	Logout out = new Logout(BaseClass.driver);
	
	out.logout();
	BaseClass.closeBrowser();
	}
}
