package steps;

import org.openqa.selenium.By;
import org.junit.Assert;
import Base.BaseClass;
import io.cucumber.java.en.*;

public class Orange {

    @Given("user is on OrangeHRM login page")
    public void user_is_on_login_page() {
        BaseClass.driver.get("https://opensource-demo.orangehrmlive.com/");
    }

    @When("user enters username {string} and password {string}")
    public void user_enters_credentials(String username, String password) {
        BaseClass.driver.findElement(By.name("username")).sendKeys(username);
        BaseClass.driver.findElement(By.name("password")).sendKeys(password);
    }

    @When("user clicks on login button")
    public void user_clicks_login() {
        BaseClass.driver.findElement(By.xpath("//button[@type='submit']")).click();
    }

    @Then("user should see Dashboard page")
    public void validate_dashboard() {
        Assert.assertTrue(
            BaseClass.driver.findElement(By.xpath("//h6[text()='Dashboard']")).isDisplayed()
        );
    }

    @Then("error message should be displayed")
    public void validate_invalid_login_error() {
        Assert.assertEquals(
            "Invalid credentials",
            BaseClass.driver.findElement(By.xpath("//p[text()='Invalid credentials']")).getText()
        );
    }

    @Then("required error message should be displayed")
    public void validate_empty_login_error() {
        Assert.assertTrue(
            BaseClass.driver.findElements(By.xpath("//span[text()='Required']")).size() > 0
        );
    }
}