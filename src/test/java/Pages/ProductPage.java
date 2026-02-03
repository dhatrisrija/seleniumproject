package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {

    WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    By productTitle = By.id("productTitle");
    By addToCart = By.className("a-button-text");
    By price = By.className("a-price-whole");

    public boolean isTitleDisplayed() {
        return driver.findElement(productTitle).isDisplayed();
    }

    public void addToCart() {
        driver.findElement(addToCart).click();
    }

    public String getPrice() {
        return driver.findElement(price).getText();
    }
}