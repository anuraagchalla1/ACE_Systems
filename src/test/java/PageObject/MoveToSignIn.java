package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MoveToSignIn {
public WebDriver driver;
public MoveToSignIn(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver,this);
}
	@FindBy(xpath = "/html/body/div/header/div[1]/div/ul/li[2]/a")
	WebElement signIn;
	
	public void clickSignIn() {
		signIn.click();
	}
	

}

