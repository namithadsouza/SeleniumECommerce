package org.ecommerce.driver;

import org.ecommerce.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public final class DriverFactory {

    private static final ThreadLocal<WebDriver> threadLocalDriver = new ThreadLocal<>();

    private DriverFactory() {}

    public static void initDriver() {
        String browser = resolveBrowser();
        WebDriver driver;

        switch (browser) {
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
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