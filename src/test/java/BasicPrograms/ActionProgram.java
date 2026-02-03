package BasicPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ActionProgram {
	public static void main(String[]args) throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/droppable");
		WebElement drop = driver.findElement(By.id("droppable"));
		WebElement drag = driver.findElement(By.id("draggable"));
		Actions act = new Actions(driver);
		act.dragAndDrop(drag, drop).perform();
		Thread.sleep(2000);
		
		/*
		driver.get("https://demoqa.com/buttons");
		
		Actions act = new Actions(driver);
		WebElement dc = driver.findElement(By.id("doubleClickBtn"));
		WebElement rc = driver.findElement(By.id("rightClickBtn"));
		WebElement nc = driver.findElement(By.xpath("//button[text()='Click Me']"));
		
		act.doubleClick(dc).perform();
		Thread.sleep(2000);
	
		act.contextClick(rc).perform();
		Thread.sleep(2000);
		
		act.click(nc).perform();
		Thread.sleep(2000);
		
		act.moveToElement(dc);
		act.clickAndHold(nc).perform();
		act.release().perform();
		*/
		
		driver.close();
		
	}
}
