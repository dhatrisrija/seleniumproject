package TestngProgram;

import Base.BaseClass;
import Pages.*;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Pages.CartPage;
import Pages.HomePage;
import Pages.ProductPage;
import Pages.SearchResultsPage;

import java.util.Set;

public class AmazonTests  {

    HomePage home;
    SearchResultsPage results;
    ProductPage product;
    CartPage cart;

    @BeforeMethod
    public void setup() {
    	BaseClass. openBrowser("https://www.amazon.in/");
        home = new HomePage(BaseClass.driver);
        results = new SearchResultsPage(BaseClass.driver);
        product = new ProductPage(BaseClass.driver);
        cart = new CartPage(BaseClass.driver);
    }

//    @Test
//    public void verifyHomePageTitle() {
//        Assert.assertTrue(home.getTitle().contains("Amazon"));
//    }

    @Test
    public void verifyProductSearch() {
        home.searchProduct("Laptop");
        Assert.assertTrue(results.getProductCount() > 0);
    }

    @Test
    public void verifyProductNavigation() {
        home.searchProduct("Washing Machine");
        results.clickFirstProduct();

        String parent = BaseClass.driver.getWindowHandle();
        Set<String> windows = BaseClass.driver.getWindowHandles();

        for (String win : windows) {
            if (!win.equals(parent)) {
            	BaseClass.driver.switchTo().window(win);
            }
        }

        Assert.assertTrue(product.isTitleDisplayed());
    }

    @Test
    public void addProductToCart() {

        home.searchProduct("Shoes");
        results.clickFirstProduct();

        // switch to child window ONLY
        String parent = BaseClass.driver.getWindowHandle();
        for (String win : BaseClass.driver.getWindowHandles()) {
            if (!win.equals(parent)) {
                BaseClass.driver.switchTo().window(win);
                break;
            }
        }

        product.addToCart();

        Assert.assertTrue(cart.isProductAdded(),
                "Product was NOT added to cart");
    }

    @AfterMethod
    public void end() {
    	BaseClass.closeBrowser();
    }
}