package BasicPrograms;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
public class Example {
	
	    public static void main(String[] args) throws InterruptedException {

	        WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("https://www.google.com/");
	        WebElement text = driver.findElement(By.name("q"));
	        WebElement searchbtn = driver.findElement(By.name("btnk"));
	        JavascriptExecutor js = (JavascriptExecutor)driver;
	        js.executeScript("arguments[0].value='selenium';", text);
	    	Thread.sleep(2000);
	    	js.executeScript("arguments[0].click();",searchbtn);
	    	js.executeScript("arguments[0].scrollIntoView(true);",searchbtn);
	    	Thread.sleep(6000);
	    	js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
	    	Thread.sleep(2000);
	    	js.executeScript("window.scrollTo(500,0)");
	        driver.quit();

	    }
	}


