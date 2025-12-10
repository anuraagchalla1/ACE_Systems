package TestCases;

import org.testng.annotations.Test;

import PageObject.Audiocodes;

public class TC_003_audiocodes extends TC_002_login{
public Audiocodes AC;
@Test
public void NavigateTo() {
	AC = new Audiocodes(driver);
	AC.AudioCodesClick();
	log.info("navigate to audiocodes");
}
}
