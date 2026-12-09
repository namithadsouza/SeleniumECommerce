package org.ecommerce.tests;

import org.ecommerce.config.ConfigReader;
import org.ecommerce.pages.CartPage;
import org.ecommerce.pages.DashBoardPage;
import org.ecommerce.pages.LoginPage;
import org.ecommerce.pages.ThankYouPage;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class E2ECheckOutTest extends SessionTest {
    @Test
    public void checkoutFlow() throws InterruptedException {
        SoftAssert softAssert= new SoftAssert();

        LoginPage loginPage = new LoginPage(getCurrentDriver());
        loginPage.goToHomePage();
        DashBoardPage dashboardPage = loginPage.login(ConfigReader.get("email"), ConfigReader.get("password"));
        dashboardPage.addProductToCart("ZARA COAT 3");
        String message = dashboardPage.getMessage();
        softAssert.assertEquals(message, "Product Added To Cart");
        CartPage cartpage =dashboardPage.gotoCart();
        softAssert.assertTrue(cartpage.itemIsPresentInCart("ZARA COAT 3"));
        cartpage.checkOut();
        cartpage.selectCountry("ind", "India");
        ThankYouPage thankYouPage=cartpage.confirmOrder();
        String thankYouMessage = thankYouPage.getMessage();
        softAssert.assertEquals(thankYouMessage,"THANKYOU FOR THE ORDER.");
        softAssert.assertAll();
    }

}
