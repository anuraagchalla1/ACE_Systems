package TestCases;

import org.testng.annotations.Test;

import BaseClass.Base;
import PageObject.MoveToSignIn;

public class TC_001_moveToSignIn extends Base{
public MoveToSignIn MTS;
@Test
public  void moveTo() {
	MTS = new MoveToSignIn(driver);
	MTS.clickSignIn();
	log.info("move to signIn page");
}
}
