package BasicPrograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SimpleProgram {
	public static void main(String[]args) throws InterruptedException
	{
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		/*
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver = new FirefoxDriver();
		*/
		
		/*
		WebDriverManager.safaridriver().setup();
		WebDriver driver1 = new SafariDriver();
		*/
		//driver.get("https://www.google.com");
		driver.get("https://www.fb.com/");
		System.out.println(driver.getTitle());
		System.out.println(driver.getPageSource());
		System.out.println(driver.getCurrentUrl());
		/*
		Thread.sleep(2000);
		driver.navigate().to("https://www.fb.com/");
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().forward();
		driver.navigate().refresh();
		Thread.sleep(2000);
		driver.close();
		*/
		
	}
}
