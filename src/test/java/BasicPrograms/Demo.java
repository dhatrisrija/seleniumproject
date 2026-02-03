package BasicPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo {
	public static void main(String[]args) throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver1 = new ChromeDriver();
		driver1.get("https://www.facebook.com/r.php?entry_point=login");
		//driver1.get("https://www.google.com/");
//		System.out.println(driver.getTitle());
//		System.out.println(driver.getPageSource());
//		System.out.println(driver.getCurrentUrl());
		Thread.sleep(2000);
		//driver1.navigate().to("https://demoqa.com/text-box");
		Thread.sleep(2000);
//		driver.navigate().back();
//		Thread.sleep(2000);
//		driver.navigate().forward();
//		driver.navigate().refresh();
//		Thread.sleep(2000);
		WebElement firstname = driver1.findElement(By.xpath("//input[@name='firstname']"));
		WebElement lastname = driver1.findElement(By.xpath("//input[@name='lastname']"));
		WebElement email = driver1.findElement(By.xpath("//input[@type='email']"));
		WebElement currAdd = driver1.findElement(By.xpath("//textarea[@id='currentAddress']"));
		WebElement perAdd = driver1.findElement(By.xpath("//*[@id='permanentAddress']"));
		WebElement radio1 = driver1.findElement(By.xpath("//*[@id='impressiveRadio']"));
		radio1.click();
		Thread.sleep(2000);
		firstname.sendKeys("Dhatri");
		Thread.sleep(2000);
		lastname.sendKeys("sri");
//		email.sendKeys("srija67@gmail.com");
//		Thread.sleep(2000);
//		currAdd.sendKeys("guntur");
//		Thread.sleep(2000);
//		perAdd.sendKeys("guntur");
//		Thread.sleep(2000);
		
	    WebElement submitbtn = driver1.findElement(By.xpath("//button[contains(@id,'submit')]"));
		submitbtn.click();
		Thread.sleep(2000);
		
		driver1.close();
	}
}
