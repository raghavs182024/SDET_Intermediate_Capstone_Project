package tests;

import utils.ExcelReader;

import org.testng.annotations.*;

import java.util.List;

import org.openqa.selenium.*;
import com.aventstack.extentreports.*;

import actions.StockActions;
import base.BaseClass;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class StockValidation {
	WebDriver driver;
    Logger log = LoggerFactory.getLogger(StockValidation.class);
    StockActions actions;

    @BeforeSuite
    public void setupReport() {
        BaseClass.initReport();
    }

    @Parameters("browser")
    @BeforeMethod
    public void setup(String browser) {
        BaseClass.initDriver(browser);
        driver = BaseClass.getDriver();
        ExtentTest test = BaseClass.getExtent().createTest("NSE Navigation Test on " + browser);
        BaseClass.setExtentTest(test);
        actions = new StockActions();
        log.info("Test started on browser: ", browser);
    }

    @Test(dataProvider = "stockNames")
    public void validateNSEStockDetails(String stock) {
        try {
        	actions.launchHomePage();
            actions.clickNifty50();
            actions.navigateToStockList();
            
            log.info("Validating stock: ", stock);
            actions.extractExpectedStockDetails(stock);
            actions.clickOnStockLink(stock);
            actions.extractActualStockDetails();
            actions.validateStockDetails();
        } catch (AssertionError ae) {
        	log.error("Assertion failed for stock: ", stock, ae);
            BaseClass.getExtentTest().fail("Assertion failed for " + stock + ": " + ae.getMessage());
            throw ae;
        } catch (Exception e) {
            log.error("Test failed for stock: ", stock, e);
            BaseClass.getExtentTest().fail("Test failed for " + stock + ": " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
    
    @DataProvider(name = "stockNames")
    public Object[][] getStockSymbols() {
        String filePath = "src/test/resources/StockData.xlsx";
        log.info("Reading stock names from Excel file: " + filePath + " and Sheet: Stocks");
        return ExcelReader.getStockSymbols(filePath, "Stocks");
    }

    @AfterMethod
    public void tearDown() {
        BaseClass.quitDriver();
        log.info("Test completed");
    }

    @AfterSuite
    public void flushReport() {
        BaseClass.flushReport();
    }

}
