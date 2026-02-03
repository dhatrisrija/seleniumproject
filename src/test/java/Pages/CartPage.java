package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    By cartButton = By.className("a-button-text");
    By quantity = By.className("a-declarative");

    public void openCart() {
        driver.findElement(cartButton).click();
    }
  
        public boolean isProductAdded() {
            return driver.getPageSource().contains("Added to Cart");
        }
    

    public boolean isQuantityOne() {
        return driver.findElement(quantity).getAttribute("value").equals("1");
    }
}
