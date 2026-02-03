package Pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SearchResultsPage {

    WebDriver driver;

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    By products = By.xpath("//div[@data-component-type='s-search-result']");
    By firstProduct = By.xpath("(//div[@data-component-type='s-search-result']//h2//span)[4]");


    public int getProductCount() {
        List<WebElement> list = driver.findElements(products);
        return list.size();
    }

    public void clickFirstProduct() {
        driver.findElement(firstProduct).click();
    }
}