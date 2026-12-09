package org.ecommerce.driver;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.ecommerce.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public final class DriverFactory {

    private static final ThreadLocal<WebDriver> threadLocalDriver = new ThreadLocal<>();
    private static final Logger logger = LogManager.getLogger(DriverFactory.class);
    private DriverFactory() {}

    public static void initDriver() {
        String browser = resolveBrowser();
        WebDriver driver;

        switch (browser) {
            case "chrome":
                ChromeOptions options= resolveChromeOptions();
                driver = new ChromeDriver(options);
                break;
            case "edge":
                EdgeOptions edgeOptions = resolveEdgeOptions();
                driver = new EdgeDriver(edgeOptions);
                break;
            default:
                throw new IllegalArgumentException(
                        "Unsupported browser '" + browser + "'. Supported: chrome, edge");
        }

        threadLocalDriver.set(driver);      // store first, so quitDriver() can always close it
        driver.manage().window().maximize();
    }

    /** Priority: -Dbrowser (Maven/IntelliJ) -> config.properties -> "chrome" */
    private static String resolveBrowser() {
        String fromSystem = System.getProperty("browser");
        String browser = (fromSystem != null && !fromSystem.isBlank())
                ? fromSystem
                : ConfigReader.get("browser", "chrome");
        return browser.trim().toLowerCase();
    }

    private static ChromeOptions resolveChromeOptions(){
        ChromeOptions options = new ChromeOptions();
        // Reads -Dheadless=true from Maven; defaults to false
        boolean isHeadless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        if (isHeadless) {
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--window-size=1920,1080");

        }
        logger.info("Tests are running in Chrome in {} mode", isHeadless ? "headless" : "headed");
        return options;
    }

    private static EdgeOptions resolveEdgeOptions(){
        EdgeOptions options = new EdgeOptions();
        // Reads -Dheadless=true from Maven; defaults to false
        boolean isHeadless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        if (isHeadless) {
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--window-size=1920,1080");

        }
        logger.info("Tests are running in Edge in {} mode", isHeadless ? "headless" : "headed");
        return options;
    }

    public static WebDriver getDriver() {
        return threadLocalDriver.get();
    }

    public static void quitDriver() {
        WebDriver driver = threadLocalDriver.get();
        if (driver != null) {
            driver.quit();
            threadLocalDriver.remove();
        }
    }
}