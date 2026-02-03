package BasicPrograms;

import java.time.Duration;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Amazon {
	public static void main(String[]args)
	{
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		driver.get(" https://www.amazon.in/");
		WebElement searchbox = driver.findElement(By.id("twotabsearchtextbox"));
		WebElement searchbtn = driver.findElement(By.id("nav-search-submit-button"));
		searchbox.sendKeys("Samsung Galaxy M14");
		searchbtn.click();
		WebElement firstProduct =
			    driver.findElement(By.xpath("(//div[@data-component-type='s-search-result']//h2//span)[4]"));

	        String parentWindow = driver.getWindowHandle();
	        firstProduct.click();

	        // 6. Handle new window/tab
	        Set<String> allWindows = driver.getWindowHandles();
	        for (String win : allWindows) {
	            if (!win.equals(parentWindow)) {
	                driver.switchTo().window(win);
	            }
	        }

	        // 7. Get product title
	        WebElement productTitle =
	                driver.findElement(By.id("productTitle"));
	        String productName = productTitle.getText();
	        System.out.println("Product Name: " + productName);

	        // 8. Get product price (if available)
	        
	            WebElement price =
	                    driver.findElement(By.xpath("//span[@class='a-price-whole']"));
	            System.out.println("Product Price: ₹" + price.getText());
	        
//	        catch (Exception e) {
//	            System.out.println("Price not available");
//	        }
//		
	}
}
