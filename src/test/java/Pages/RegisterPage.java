package Pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class RegisterPage {
	     WebDriver driver;
	     public RegisterPage(WebDriver driver)
	     {
	    	 this.driver=driver;
	    	 PageFactory.initElements(driver,this);
	     }
	     @FindBy(xpath = "//button[text()='Login']") WebElement loginButton;
	     @FindBy(id ="newUser") WebElement newuser;
	     @FindBy(id ="firstname") WebElement fn;
	     @FindBy(id ="lastname") WebElement ln;
	     @FindBy(id="userName") WebElement username;
	     @FindBy(id="password") WebElement password; 
	     @FindBy(id="register") WebElement reg;
	     
	     public void clickLogin(){
	    	loginButton.click();
	     }
	     public void newuser()
	     {
	    	JavascriptExecutor js = (JavascriptExecutor) driver;
	    	js.executeScript("arguments[0].click();", newuser);
	     }
	     public void enterUser() {
	    	 username.sendKeys("dhatri675");
	     }
	     public void enterPassword() {
	    	 password.sendKeys("Srija@675");
	     }
	     public void fistName() {
	    	 fn.sendKeys("Dhatri");
	     }
	     public void lastName() {
	    	 ln.sendKeys("sri");
	     }
	     public void clickRegister() {
	    	    ((JavascriptExecutor) driver)
	    	        .executeScript("arguments[0].click();", reg);
	    	}

	
}
