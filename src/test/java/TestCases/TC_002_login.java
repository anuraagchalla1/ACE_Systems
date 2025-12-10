package TestCases;

import org.testng.annotations.Test;

import PageObject.SignIn;

public class TC_002_login extends TC_001_moveToSignIn{
public SignIn si;
@Test
public void enterIntoApplication() throws InterruptedException {
	si = new SignIn(driver);
	si.setEmail(rb.getString("Uname"));
	log.info("Email entered");
	si.setPass(rb.getString("Password"));
	log.info("Password entered");
	si.clickSignIn();
	log.info("SignIn clicked");
	Thread.sleep(3000);
}
}
