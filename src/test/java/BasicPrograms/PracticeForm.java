package BasicPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PracticeForm {
	public static void main(String[]args)
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/automation-practice-form");
		WebElement fn = driver.findElement(By.id("firstName"));
		fn.sendKeys("Dhatri");
		WebElement ln = driver.findElement(By.id("lastName"));
		ln.sendKeys("srija");
		WebElement email = driver.findElement(By.id("userEmail"));
		email.sendKeys("srija76@gmail.com");
		WebElement gender = driver.findElement(By.xpath("//label[text() = 'Female']"));
		gender.click();
		WebElement mn = driver.findElement(By.id("userNumber"));
		mn.sendKeys("6752901437");
		WebElement dob = driver.findElement(By.id("dateOfBirthInput"));
		
		dob.clear();
		dob.sendKeys("28 Oct 2003");
		WebElement sc = driver.findElement(By.id("subjectsContainer"));
		sc.sendKeys("selenium with java");
		WebElement hobbies = driver.findElement(By.xpath("//label[text() ='Music']"));
		hobbies.click();
		WebElement ca = driver.findElement(By.id("currentAddress"));
		ca.sendKeys("Guntur");
		WebElement state = driver.findElement(By.id("state"));
		Select s = new Select(state);
		s.selectByVisibleText("NCR");
		WebElement city = driver.findElement(By.id("city"));
		Select s1 = new Select(city);
		s1.selectByVisibleText("");
		WebElement submit = driver.findElement(By.id("submit"));
		submit.click();
		driver.close();
	}
}
