package BasicPrograms;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AlertProgram {

	public static void main(String[]args) throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/alerts");
		/*
		 
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		WebElement simple = driver.findElement(By.xpath("//button[contains(text(),'Alert')]"));
		WebElement confirm = driver.findElement(By.xpath("//button[contains(text(),'Confirm')]"));
		WebElement prompt = driver.findElement(By.xpath("//button[contains(text(),'Prompt')]"));
		
		simple.click();
		Thread.sleep(2000);
		Alert a = driver.switchTo().alert();
		System.out.println(a.getText());
		a.accept();
		
		confirm.click();
		Thread.sleep(2000);
		a = driver.switchTo().alert();
		a.dismiss();
		Thread.sleep(2000);
		
		prompt.click();
		Thread.sleep(2000);
		a = driver.switchTo().alert();
		a.sendKeys("hello");
		a.accept();
		Thread.sleep(2000);
		
		*/
		//alert
		WebElement alertbtn = driver.findElement(By.id("alertButton")) ;
		alertbtn.click();
		Alert a = driver.switchTo().alert();
		System.out.println(a.getText());
		a.accept();
		
		//timer
		WebElement timer = driver.findElement(By.id("timerAlertButton"));
		timer.click();
		Thread.sleep(5000);
		a = driver.switchTo().alert();
		a.accept();
		
		//confirm
		WebElement confirm = driver.findElement(By.id("confirmButton"));
		confirm.click();
		a = driver.switchTo().alert();
		Thread.sleep(2000);
		a.dismiss();
		
		// prompt
		WebElement prompt = driver.findElement(By.id("promptButton"));
		prompt.click();
		Thread.sleep(2000); 
		a = driver.switchTo().alert();
		a.sendKeys("hello");
		a.accept();
		
		driver.close();
		
	}
}
