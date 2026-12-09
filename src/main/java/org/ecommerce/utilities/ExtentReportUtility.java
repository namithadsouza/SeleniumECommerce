package org.ecommerce.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportUtility {
    public ExtentReportUtility() {

    }

    private static final ExtentReports extent = createInstance();
    private static final ThreadLocal<ExtentTest> tlTest = new ThreadLocal<>();

    private static ExtentReports createInstance() {
        ExtentSparkReporter spark = new ExtentSparkReporter("target/extent-report.html");
        spark.config().setDocumentTitle("E-commerce Automation");
        spark.config().setReportName("Regression Run");
        spark.config().setTheme(Theme.STANDARD);
        ExtentReports reports = new ExtentReports();
        reports.attachReporter(spark);
        reports.setSystemInfo("OS", System.getProperty("os.name"));
        reports.setSystemInfo("Java", System.getProperty("java.version"));
        return reports;
    }

    public static ExtentTest startTest(String name, String category) {
        ExtentTest test = extent.createTest(name).assignCategory(category);
        tlTest.set(test);
        return test;
    }

    public static ExtentTest getTest() {
        return tlTest.get();
    }

    public static void flush() {
        extent.flush();
    }
}
