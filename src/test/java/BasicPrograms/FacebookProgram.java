package BasicPrograms;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FacebookProgram {
	
		public static void main(String[]args) throws InterruptedException
		{
			WebDriverManager.chromedriver().setup();
			WebDriver driver1 = new ChromeDriver();
			driver1.get("https://www.facebook.com/r.php?entry_point=login");
			
			driver1.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
			WebElement firstname = driver1.findElement (By.name("firstname"));
			firstname.sendKeys("Dhatri");
			WebElement lastname = driver1.findElement(By.name("lastname"));
			lastname.sendKeys("sri");
			
			WebElement email = driver1.findElement(By.name("reg_email__"));
			email.sendKeys("srija67@gmail.com");
			
			WebElement pwd = driver1.findElement(By.name("reg_passwd__"));
			pwd.sendKeys("navap@irtahd");
			
			Select day = new Select(driver1.findElement(By.id("day")));
			day.selectByVisibleText("30");
			Select month = new Select(driver1.findElement(By.id("month")));
			month.selectByVisibleText("Oct");
			Select year = new Select(driver1.findElement(By.id("year")));
			year.selectByVisibleText("2003");
			
			WebElement gender = driver1.findElement(By.xpath("//input[@type='radio' and @value='1']"));
			gender.click();

			WebElement submit = driver1.findElement(By.name("websubmit"));
			submit.click();
			driver1.close();
		}
	
}
