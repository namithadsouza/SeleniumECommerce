package org.ecommerce.tests;

import org.ecommerce.config.ConfigReader;
import org.ecommerce.pages.DashBoardPage;
import org.ecommerce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @DataProvider(name = "invalidLoginCredentials")
    Object[][] invalidCredentials() {
        return new Object[][]{{"namitha@gmail.com", "Namitha@98"},
                {"namithadsouza99@gmail.com", "Namitha"}};
    }

    @Test
    void validLogin() {
        LoginPage loginPage = new LoginPage(getCurrentDriver());
        loginPage.goToHomePage();
        DashBoardPage dashboardPage = loginPage.login(ConfigReader.get("email"), ConfigReader.get("password"));
        Assert.assertEquals(dashboardPage.getLoginMessage(), "Login Successfully");
    }

    @Test(dataProvider = "invalidLoginCredentials")
    void invalidLogin(String email, String password) {
        LoginPage loginPage = new LoginPage(getCurrentDriver());
        loginPage.goToHomePage();
        loginPage.login(email, password);
        Assert.assertEquals(loginPage.getMessage(), "Incorrect email or password.");
    }
}
