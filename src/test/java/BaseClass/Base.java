package BaseClass;

import java.time.Duration;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.*;

public class Base {
	public static WebDriver driver;
	public Logger log;
	public ResourceBundle rb;
	@BeforeSuite
	@Parameters({"browser","url"})
	public void openapplication(String br,String URL) {
	if(br.equals("chrome")) {
	driver = new ChromeDriver();
	} 
	else if(br.equals("safari")) {
	driver = new SafariDriver();
	}
	driver.get(URL);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	rb = ResourceBundle.getBundle("data");
	log = Logger.getLogger("ACE_Systems");
    PropertyConfigurator.configure("log4j.properties");
	}
	
	@AfterSuite
	public void close() {
		driver.close();
	}
}
