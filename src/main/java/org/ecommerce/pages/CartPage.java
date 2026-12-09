package org.ecommerce.pages;

import org.ecommerce.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class CartPage extends BasePage {

    private static final By checkOut       = By.xpath("//button[normalize-space()='Checkout']");
    private static final By products       = By.cssSelector(".cartSection h3");
    private static final By countryInput   = By.cssSelector("input[placeholder='Select Country']");
    private static final By countryOptions = By.cssSelector(".ta-results .ta-item");
    private static final By submitOrder    = By.cssSelector(".action__submit");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void checkOut() {
        click(checkOut);
        waitForPartialUrl(ConfigReader.get("checkoutUrl"));
    }

    public boolean itemIsPresentInCart(String name) {
        List<WebElement> elementList = getElements(products);
        return elementList.stream()
                .anyMatch(product -> product.getText().equalsIgnoreCase(name));
    }

    public CartPage selectCountry(String searchText, String country) {
        selectFromAutoSuggest(countryInput, searchText, countryOptions, country);
        return this;
    }

    public ThankYouPage confirmOrder() {
        click(submitOrder);
        waitForPartialUrl(ConfigReader.get("thanksPageUrl"));
        return new ThankYouPage(driver);
    }
}
