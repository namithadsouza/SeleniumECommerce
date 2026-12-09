package org.ecommerce.tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.ecommerce.driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class SessionTest {
    protected final Logger logger = LogManager.getLogger(getClass());
    @BeforeClass
    void setUp() throws Exception {
        DriverFactory.initDriver();
    }

    @AfterClass(alwaysRun = true)
    void tearDown(){
        DriverFactory.quitDriver();
    }

    WebDriver getCurrentDriver(){
        return DriverFactory.getDriver();
    }

}
