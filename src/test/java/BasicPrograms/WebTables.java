package BasicPrograms;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebTables {
	public static void main(String[]args) throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver1 = new ChromeDriver();
		driver1.get("https://www.w3schools.com/html/html_tables.asp");
		/*
		WebElement dd = driver1.findElement((By.xpath("//select[@id='oldSelectMenu']")));
		Select s = new Select(dd);
		
		s.selectByIndex(3);
		Thread.sleep(2000);
		s.deselectByVisibleText("magenta");
		
		Thread.sleep(2000);
		s.deselectByIndex(3);
		*/
		WebElement tab = driver1.findElement(By.id("customers"));
		List<WebElement> data = tab.findElements(By.tagName("tr"));
		for(WebElement ele : data)
		{
			System.out.println(ele.getText());
		}
		Thread.sleep(2000);
		driver1.close();
		
	}
}
