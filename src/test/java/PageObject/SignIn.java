package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignIn {
	public WebDriver driver;
	public SignIn(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
		}
	@FindBy(id="email")
	WebElement Enter_email;
	
	@FindBy(xpath="//*[@title='Password']")
	WebElement Enter_pass;
	
	@FindBy(id="send2")
	WebElement Enter_signIn;
	
	public void setEmail(String Uname) {
		Enter_email.sendKeys(Uname);
	}
	public void setPass(String Password) {
		Enter_pass.sendKeys(Password);
	}
	public void clickSignIn() {
		Enter_signIn.click();
	}
	}
