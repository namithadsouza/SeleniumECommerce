package org.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ThankYouPage extends BasePage {
    public ThankYouPage(WebDriver driver) {
        super(driver);
    }
    private static final By message = By.cssSelector(".hero-primary");

    public String getMessage(){
      return   getText(message);
    }

}
