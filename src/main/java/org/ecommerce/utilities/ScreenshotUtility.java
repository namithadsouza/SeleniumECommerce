package org.ecommerce.utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ScreenshotUtility {
    private static final Logger logger = LogManager.getLogger(ScreenshotUtility.class);
    private static final Path SCREENSHOT_DIR = Paths.get("target", "screenshots");

    private ScreenshotUtility() {
    }

    public static byte[] takeScreenshot(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }


    public static String buildFileName(ITestResult result) {
        String className = result.getTestClass().getRealClass().getSimpleName();
        String methodName = result.getMethod().getMethodName();
        String raw = className + "_" + methodName + "_" + DateTimeUtility.getCurrentTimeStamp();
        return raw.replaceAll("[^a-zA-Z0-9._-]", "_");
    }


    public static Path saveScreenshot(byte[] screenshot, String fileName) {
        try {
            Files.createDirectories(SCREENSHOT_DIR);
            Path file = SCREENSHOT_DIR.resolve(fileName + ".png");
            Files.write(file, screenshot);
            logger.info("Screenshot saved: {}", file.toAbsolutePath());
            return file;
        } catch (IOException e) {
            logger.error("Could not save screenshot {}", fileName, e);
            return null;
        }
    }
}

