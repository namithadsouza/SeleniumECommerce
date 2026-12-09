package org.ecommerce.listener;

import com.aventstack.extentreports.ExtentTest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.ecommerce.driver.DriverFactory;
import org.ecommerce.utilities.ExtentReportUtility;
import org.ecommerce.utilities.ScreenshotUtility;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.Base64;

public class TestListener implements ITestListener {
    protected final Logger logger= LogManager.getLogger(getClass());

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("test passed successfully {}", result.getName());
        ITestListener.super.onTestSuccess(result);
        ExtentReportUtility.getTest().pass("Test case is passed ");

    }



    @Override
    public void onTestFailure(ITestResult result) {
        logger.info("test failed ! {}", result.getName());
        ExtentTest test= ExtentReportUtility.getTest();
        test.fail(result.getThrowable());

        WebDriver driver = DriverFactory.getDriver();
        if (driver == null) {
            logger.warn("Driver is null, cannot capture screenshot for {}", result.getName());
            return;
        }
        try {
            byte[] shot = ScreenshotUtility.takeScreenshot(driver);
            String name = ScreenshotUtility.buildFileName(result);
            ScreenshotUtility.saveScreenshot(shot, name);
            String base64 = Base64.getEncoder().encodeToString(shot);
            test.addScreenCaptureFromBase64String(base64, "Failure screenshot"+name);
        } catch (Exception e) {
            logger.error("Unable to capture screenshot for {}", result.getName(), e);
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentReportUtility.flush();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String name = result.getMethod().getMethodName();
        String category = result.getTestClass().getRealClass().getSimpleName();
        ExtentReportUtility.startTest(name, category);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentReportUtility.getTest().skip("Skipped: " + result.getThrowable());
    }
}


