package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
     WebDriver driver;
     public LoginPage(WebDriver driver)
     {
    	 this.driver=driver;
    	 PageFactory.initElements(driver,this);
     }
     @FindBy(xpath = "//button[text()='Login']") WebElement loginButton;
     @FindBy(id="userName") WebElement username;
     @FindBy(id="password") WebElement password;
     
     public void clickLogin(){
    	loginButton.click();
     }
     public void enterUser() {
    	 username.sendKeys("dhatri675");
     }
     public void enterPassword() {
    	 password.sendKeys("Srija@675");
     }
}
