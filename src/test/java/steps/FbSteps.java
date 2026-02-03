package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Base.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class FbSteps {

    @Given("User is on the facebook login page")
    public void user_is_on_the_facebook_login_page() {
        BaseClass.openBrowser("https://www.facebook.com/");
    }

    @When("user enter username and password")
    public void user_enter_username_and_password() throws InterruptedException {
        BaseClass.driver.findElement(By.id("email")).sendKeys("user1");
        Thread.sleep(2000);

        BaseClass.driver.findElement(By.id("pass")).sendKeys("pass1");
        Thread.sleep(2000);
    }

    @When("clicks on login button")
    public void clicks_on_login_button() throws InterruptedException {
        BaseClass.driver.findElement(By.name("login")).click();
        Thread.sleep(2000);
    }

    @Then("user should be in home page")
    public void user_should_be_in_home_page() {
        System.out.println("Successful login");
    }

    @Then("close the browser")
    public void close_the_browser() {
        BaseClass.closeBrowser();
    }
}