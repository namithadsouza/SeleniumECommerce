package org.ecommerce.tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.ecommerce.driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected final Logger logger = LogManager.getLogger(getClass());
    @BeforeMethod
    void setUp() throws Exception {
        DriverFactory.initDriver();
    }

    @AfterMethod(alwaysRun = true)
    void tearDown(){
        DriverFactory.quitDriver();
    }

    WebDriver getCurrentDriver(){
        return DriverFactory.getDriver();
    }

}
