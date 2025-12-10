package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class mp114 {
public WebDriver driver;
public mp114(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}
@FindBy(xpath="(//*[@class='product-item-info'])[1]")
WebElement mp114Codes;

public void Clickmp114() {
	mp114Codes.click();
}
}
