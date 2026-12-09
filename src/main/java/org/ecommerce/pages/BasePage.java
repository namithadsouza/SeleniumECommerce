package org.ecommerce.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.ecommerce.exceptions.SeleniumTimeOutException;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BasePage {

    protected final Logger logger = LogManager.getLogger(getClass());

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected void click(By locator){
        logger.info("Clicking element: {}", locator);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        }catch (TimeoutException e){
            logger.error("time out while waiting for the element to become clickable {}", locator,e);
            throw new SeleniumTimeOutException("time out at the locator "+locator);
        }
    }

    protected void waitForUrl(String url){
        logger.info("Waiting for URL: {}", url);
        try {
            wait.until(ExpectedConditions.urlToBe(url));
        }catch (TimeoutException e){
            logger.error("time out while waiting for the url {}", url,e);
            throw new SeleniumTimeOutException("time out at the url "+url);
        }
    }

    protected void type(By locator, String value){
        logger.info("Enter {} value into locator {}", value, locator);
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(value);
        }catch (TimeoutException e){
            logger.error("time out while waiting for the locator {}", locator,e);
            throw new SeleniumTimeOutException("time out at the locator "+locator);
        }
    }

    protected String getText(By locator) {
        try {
            String text = wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
            logger.debug("Text of {} = '{}'", locator, text);
            return text;
        } catch (TimeoutException e) {
            logger.error("Could not read text, element not visible: {}", locator, e);
            throw e;
        }
    }
        protected List<WebElement> getElements(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            List<WebElement> elements = driver.findElements(locator);
            logger.info("number of elements returned is {} ", elements.size());
            return elements;
        } catch (TimeoutException e) {
            logger.error("Could not read text, element not visible: {}", locator, e);
            throw e;
        }
    }
    protected void waitForElementDisappearance(By locator){
            wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    protected void waitForPartialUrl(String url){
        logger.info("Waiting for partial URL: {}", url);
        try {
            wait.until(ExpectedConditions.urlContains(url));
        }catch (TimeoutException e){
            logger.error("time out while waiting for the url {}", url,e);
            throw new SeleniumTimeOutException("time out at the url "+url);
        }
    }

    protected WebElement getElement(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return driver.findElement(locator);
        } catch (TimeoutException e) {
            logger.error("Could not read text, element not visible: {}", locator, e);
            throw e;
        }
    }

    /**
     * Types into an autosuggest field, waits for the suggestions,
     * and clicks the option whose text matches optionText.
     */
    protected void selectFromAutoSuggest(By inputLocator, String searchText,
                                         By optionsLocator, String optionText) {
        logger.info("Selecting '{}' from autosuggest (typed '{}')", optionText, searchText);
        type(inputLocator, searchText);

        try {
            // Local wait that tolerates the list being redrawn while we read it
            WebElement match = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .ignoring(StaleElementReferenceException.class)
                    .until(d -> d.findElements(optionsLocator).stream()
                            .filter(option -> option.getText().trim()
                                    .equalsIgnoreCase(optionText.trim()))
                            .findFirst()
                            .orElse(null));   // null = keep polling

            match.click();
        } catch (TimeoutException e) {
            logger.error("Option '{}' not found for locator {}", optionText, optionsLocator, e);
            throw new SeleniumTimeOutException(
                    "Autosuggest option '" + optionText + "' not found using " + optionsLocator);
        }
    }
}
