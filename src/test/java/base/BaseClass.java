package base;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.WebDriver;
import utils.BrowserFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class BaseClass {
    private static final Logger log = LoggerFactory.getLogger(BaseClass.class);
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
    private static ExtentReports extent;
    private static Properties config;

    static {
        config = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            config.load(fis);
            log.info("Loaded config.properties");
        } catch (IOException e) {
            log.error("Failed to load config.properties", e);
        }
    }

    public static void initDriver(String browser) {
        log.info("Launching browser: {}", browser);
        driver.set(BrowserFactory.getDriver(browser));
        getDriver().manage().window().maximize();

        String baseUrl = config.getProperty("baseUrl");
        if (baseUrl != null && !baseUrl.isEmpty()) {
            getDriver().get(baseUrl);
            log.info("Navigated to {}", baseUrl);
        } else {
            log.warn("Base URL not found in config.properties");
        }
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        log.info("Closing browser");
        getDriver().quit();
        driver.remove();
    }

    public static void initReport() {
        ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
        log.info("Extent report initialized");
    }

    public static void flushReport() {
        extent.flush();
        log.info("Extent report flushed");
    }

    public static void setExtentTest(ExtentTest test) {
        extentTest.set(test);
    }

    public static ExtentTest getExtentTest() {
        return extentTest.get();
    }

    public static ExtentReports getExtent() {
        return extent;
    }
}