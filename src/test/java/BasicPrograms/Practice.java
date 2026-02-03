package BasicPrograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Practice {

	
		public static void main(String[] args) {

			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();

			driver.manage().window().maximize();
			//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			driver.get("https://demoqa.com/automation-practice-form");

			driver.findElement(By.id("firstName")).sendKeys("Dhatri");
			driver.findElement(By.id("lastName")).sendKeys("Srija");
			driver.findElement(By.id("userEmail")).sendKeys("srija76@gmail.com");
			driver.findElement(By.xpath("//label[text()='Female']")).click();
			driver.findElement(By.id("userNumber")).sendKeys("6752901437");

			// DOB
			driver.findElement(By.id("dateOfBirthInput")).click();
			new Select(driver.findElement(
			    By.className("react-datepicker__month-select")))
			    .selectByVisibleText("October");
			new Select(driver.findElement(
			    By.className("react-datepicker__year-select")))
			    .selectByVisibleText("2003");
			driver.findElement(By.xpath("//div[text()='30']")).click();

			// Subjects
			driver.findElement(By.id("subjectsInput"))
			      .sendKeys("Selenium");

			// Hobbies
			driver.findElement(By.xpath("//label[text()='Music']")).click();

			// Address
			driver.findElement(By.id("currentAddress")).sendKeys("Guntur");

			// State & City (React dropdowns)
			driver.findElement(By.id("react-select-3-input"))
			      .sendKeys("NCR", Keys.ENTER);
			driver.findElement(By.id("react-select-4-input"))
			      .sendKeys("Delhi", Keys.ENTER);

			// Submit
			driver.findElement(By.id("submit")).click();

			driver.quit();
		}
	
}
