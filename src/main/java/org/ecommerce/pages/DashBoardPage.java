package org.ecommerce.pages;

import org.ecommerce.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class DashBoardPage extends BasePage{
    public DashBoardPage(WebDriver driver) {
        super(driver);
    }
    private final static By productCard = By.cssSelector(".mb-3");
    private final By addToCart = By.cssSelector(".w-10");
    private final By cardTitle = By.cssSelector("b");
    private final By productAddMessage = By.cssSelector("div[role='alert']");
    private final By cart = By.cssSelector("button[routerlink='/dashboard/cart']");
    private final By overlay=By.cssSelector(".ng-animating");
    private final By successfullLogin = By.cssSelector(".toast-title");

    public void addProductToCart(String name){
        List<WebElement> elementList= getElements(productCard);
        WebElement elem = elementList.stream().filter(product -> product.findElement(cardTitle).getText().equalsIgnoreCase(name)).findFirst().orElseThrow();
        elem.findElement(addToCart).click();
        waitForElementDisappearance(overlay);
    }

    public String getMessage(){
        return getText(productAddMessage);
    }

   public CartPage gotoCart(){
        waitForElementDisappearance(overlay);
        click(cart);
        waitForUrl(ConfigReader.get("cartUrl"));
        return new CartPage(driver);
   }
    public String getLoginMessage(){
        return getText(successfullLogin);
    }

}
