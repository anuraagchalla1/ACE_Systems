package TestCases;

import org.testng.annotations.Test;

import PageObject.AddToCart;

public class TC_005_AddToCart extends TC_004_mp114{
public AddToCart AC;
@Test
public void moveToCart() {
	AC = new AddToCart(driver);
	AC.cart();
	log.info("Add To Cart");
}
}
