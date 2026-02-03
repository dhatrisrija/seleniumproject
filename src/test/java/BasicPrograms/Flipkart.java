package BasicPrograms;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Flipkart {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, 20);
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");

        try {
            WebElement closeBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(),'✕')]"))
            );
            closeBtn.click();
        } catch (Exception e) {
            System.out.println("Login popup not displayed");
        }
    }


    // 🔹 Scenario 1: Home Page Load & Popup Handling
    @Test(priority = 1)
    public void homePageValidation() {

        // Close login popup
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'✕')]"))).click();

        // Verify title
        Assert.assertTrue(driver.getTitle().contains("Flipkart"), "Title does not contain Flipkart");

        // Verify search box
        WebElement searchBox = driver.findElement(By.name("q"));
        Assert.assertTrue(searchBox.isDisplayed(), "Search box is not displayed");
    }

    // 🔹 Scenario 2: Product Search with Validation
    @Test(priority = 2)
    public void searchLaptop() {

        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.clear();
        searchBox.sendKeys("Laptop");
        searchBox.submit();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Laptop')]")));

        Assert.assertTrue(driver.getTitle().contains("Laptop"), "Laptop keyword not found");

        List<WebElement> products = driver.findElements(By.xpath("//div[@data-id]"));
        System.out.println("Total laptops displayed: " + products.size());
    }

    // 🔹 Scenario 3: Search Auto-Suggestion Capture
    @Test(priority = 3)
    public void autoSuggestions() {

        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.clear();
        searchBox.sendKeys("iphone");

        List<WebElement> suggestions = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//ul[contains(@class,'_1sFryS')]//li")));

        Assert.assertTrue(suggestions.size() > 0, "No auto-suggestions found");

        for (WebElement s : suggestions) {
            System.out.println(s.getText());
        }
    }

    // 🔹 Scenario 4: Apply Brand Filter and Validate Results
    @Test(priority = 4)
    public void samsungFilter() {

        driver.findElement(By.name("q")).clear();
        driver.findElement(By.name("q")).sendKeys("Mobile Phones");
        driver.findElement(By.name("q")).submit();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='SAMSUNG']"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-id]")));

        List<WebElement> productTitles = driver.findElements(By.xpath("//div[@data-id]//div[contains(@class,'_4rR01T')]"));

        for (WebElement title : productTitles) {
            Assert.assertTrue(title.getText().toUpperCase().contains("SAMSUNG"),
                    "Non-Samsung product found");
        }
    }

    // 🔹 Scenario 5: Sort Products by Price (Low to High)
    @Test(priority = 5)
    public void sortByPrice() {

        driver.findElement(By.name("q")).clear();
        driver.findElement(By.name("q")).sendKeys("Headphones");
        driver.findElement(By.name("q")).submit();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Price -- Low to High']"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-id]")));

        List<WebElement> prices = driver.findElements(By.xpath("//div[@data-id]//div[contains(@class,'_30jeq3')]"));

        int p1 = Integer.parseInt(prices.get(0).getText().replaceAll("[^0-9]", ""));
        int p2 = Integer.parseInt(prices.get(1).getText().replaceAll("[^0-9]", ""));
        int p3 = Integer.parseInt(prices.get(2).getText().replaceAll("[^0-9]", ""));

        Assert.assertTrue(p1 <= p2 && p2 <= p3, "Prices are not sorted correctly");
    }

    // 🔹 Scenario 6: Product Navigation with Window Handling
    @Test(priority = 6)
    public void smartTVNavigation() {

        driver.findElement(By.name("q")).clear();
        driver.findElement(By.name("q")).sendKeys("Smart TV");
        driver.findElement(By.name("q")).submit();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@data-id]"))).click();

        Set<String> windows = driver.getWindowHandles();
        List<String> windowList = new ArrayList<>(windows);
        driver.switchTo().window(windowList.get(1));

        Assert.assertTrue(driver.findElement(By.xpath("//span[contains(@class,'B_NuCI')]")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//div[contains(@class,'_30jeq3')]")).isDisplayed());
    }

    // 🔹 Scenario 7: Add Product to Cart and Validate Cart
    @Test(priority = 7)
    public void addToCart() {

        driver.findElement(By.xpath("//button[text()='Add to cart']")).click();

        wait.until(ExpectedConditions.urlContains("cart"));
        Assert.assertTrue(driver.getCurrentUrl().contains("cart"), "Not navigated to cart");
    }

    // 🔹 Scenario 8: Remove Product from Cart
    @Test(priority = 8)
    public void removeFromCart() {

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Remove']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Remove']"))).click();

        WebElement emptyMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'missing')]")));

        Assert.assertTrue(emptyMsg.isDisplayed(), "Cart is not empty");
    }

    // 🔹 Scenario 9: Category Navigation Using Menu
    @Test(priority = 9)
    public void categoryNavigation() {

        driver.get("https://www.flipkart.com/");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'✕')]"))).click();

        Actions act = new Actions(driver);
        WebElement fashion = driver.findElement(By.xpath("//div[text()='Fashion']"));
        act.moveToElement(fashion).perform();

        driver.findElement(By.linkText("Men's T-Shirts")).click();

        Assert.assertTrue(driver.getTitle().contains("T-Shirt"), "T-Shirt page not loaded");
    }

    // 🔹 Scenario 10: Footer Link Validation
    @Test(priority = 10)
    public void footerValidation() {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        Assert.assertTrue(driver.findElement(By.linkText("About Us")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.linkText("Help Center")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.linkText("Careers")).isDisplayed());

        driver.findElement(By.linkText("Help Center")).click();
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("help"), "Help page not opened");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
