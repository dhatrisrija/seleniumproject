package BasicPrograms;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowHandler {
	public static void main(String[]args) throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/browser-windows");	
		driver.manage().window().maximize();
		WebElement newwindow = driver.findElement(By.id("windowButton"));	
		newwindow.click();
		String main = driver.getWindowHandle();
		Set<String> s = driver.getWindowHandles();
		for(String child : s) {
			if(!child.equalsIgnoreCase(main)) {
				driver.switchTo().window(child);
				WebElement ele = driver.findElement(By.id("sampleHeading"));
				System.out.println(ele.getText());
			}
		}
		Thread.sleep(2000);
		driver. quit();
	}
}
