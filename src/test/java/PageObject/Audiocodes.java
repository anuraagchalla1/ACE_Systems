package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Audiocodes {
	public WebDriver driver;
public Audiocodes(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
	}
@FindBy(id="ui-id-7")
WebElement clickOnAC;

public void AudioCodesClick() {
	clickOnAC.click();
}
}
