package org.ecommerce.pages;

import org.ecommerce.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }
    private final static By userEmail = By.cssSelector("#userEmail");
    private final By userPassword = By.cssSelector("input[id='userPassword']");
    private final By loginButton = By.cssSelector("input[id='login']");
    private final By loginAlertMessage = By.cssSelector("div[role='alert']");

    public LoginPage goToHomePage(){
        String url = ConfigReader.get("baseUrl");
        logger.info("Navigation to url {}",url);
        driver.get(url);
        return this;
    }
    public DashBoardPage login(String userName, String password){
        type(userEmail,userName);
        type(userPassword,password);
        click(loginButton);
       // waitForUrl(ConfigReader.get("dashboardUrl"));
        return new DashBoardPage(driver);
    }
    public String getMessage(){
        return getText(loginAlertMessage);
    }
}
