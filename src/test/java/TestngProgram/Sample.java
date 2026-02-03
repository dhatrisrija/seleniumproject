package TestngProgram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


import io.github.bonigarcia.wdm.WebDriverManager;

public class Sample {
	@DataProvider(name="data")
	public Object[][] dataset()
	{
		return new Object[][] {{"selenium"}, {"cucumber"},{"java"}};
	}
	WebDriver driver;
	/*
	@Test(invocationCount = 2)
	public void login() {
		System.out.println("successful login");
	}
	
	@Test(priority = -3)
	public void logout() {
		System.out.println("successful logout");
	}
	*/
	
	@BeforeSuite
	public void openBrowser() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
	}
	@BeforeClass
	public void lanchGoogle() {
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
	}
	
	@Test(dataProvider = "data")
	@Parameters({"v1"})
	public void search(String str) throws InterruptedException {
		WebElement text = driver.findElement(By.name("q"));
		WebElement searchBtn = driver.findElement(By.name("btnK"));
		text.sendKeys(str);
		Thread.sleep(2000);
		searchBtn.click();
		Thread.sleep(2000);
	}
	
	
	@AfterSuite
	public void closeBrowser() {
		driver.close();
	}
}
