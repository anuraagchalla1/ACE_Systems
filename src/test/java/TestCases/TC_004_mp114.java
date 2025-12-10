package TestCases;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

import PageObject.mp114;

public class TC_004_mp114 extends TC_003_audiocodes{
public mp114 MP;
@Test
public void open_mp114() {
	MP = new mp114(driver);
	MP.Clickmp114();
	log.info("product mp114");
}
}
