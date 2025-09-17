package actions;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import base.BaseClass;
import utils.commonUtils;
import org.testng.Assert;
import java.time.Duration;

public class StockActions extends BaseClass {
    private final Logger log = LoggerFactory.getLogger(StockActions.class);
    private final WebDriver driver = getDriver();
    private final ExtentTest report = getExtentTest();
    private final WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    private String expectedHigh, expectedLow, actualHigh, actualLow;

    public void launchHomePage() throws InterruptedException {
        log.info("Launching NSE India homepage");
        report.info("Launching NSE India homepage");
        driver.get("https://www.nseindia.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
		// Close the banner if there's a close button 
        WebElement closeBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.cssSelector("button[class='btn-close']")));
        wait.until(ExpectedConditions.elementToBeClickable(closeBtn));
		closeBtn.click();
		Thread.sleep(1000);
	}

    public void clickNifty50() throws InterruptedException {
        WebElement nifty50 = wait.until(ExpectedConditions.presenceOfElementLocated(
        		By.xpath("//a[@class='subtitle_text']/p[contains(text(),'NIFTY 50')]")));
        
        
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nifty50);
        wait.until(ExpectedConditions.elementToBeClickable(nifty50));
        Assert.assertTrue(nifty50.isDisplayed(), "Nifty50 link is not visible");
        report.pass("Nifty50 link is visible");
        
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", nifty50);
        commonUtils.switchToNewTab(driver);
        log.info("Switched to new tab");
        report.info("Switched to new tab");
    }

    public void navigateToStockList() throws InterruptedException {	
    	wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='index'][contains(text(), 'NIFTY 50')]")));
        log.info("Nifty50 Fund page loaded.");
        report.info("Nifty50 Fund page loaded.");
        
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,750)");
		WebElement viewMoreBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
        		By.xpath("//div[@class='market_snapshort_section']//a[contains(text(), 'View More')]")));
		
        wait.until(ExpectedConditions.elementToBeClickable(viewMoreBtn));
        Assert.assertTrue(viewMoreBtn.isDisplayed(), "view More Button is not visible");
        report.pass("view More Button is visible");
        
        viewMoreBtn.click();
        commonUtils.switchToNewTab(driver);
        log.info("Switched to new tab");
        report.info("Switched to new tab");
    }

    public void extractExpectedStockDetails(String stockName) throws InterruptedException {
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	log.info("Nifty50 Watch list is loaded.");
        report.info("Nifty50 Watch list is loaded.");
        
    	((JavascriptExecutor) driver).executeScript("window.scrollBy(0,200)");
    	WebElement stockHigh = wait.until(ExpectedConditions.presenceOfElementLocated(
        		By.xpath("//td[@headers='" + stockName + "']/parent::tr/td[@data-ws-symbol-col='" + stockName + "-yearHigh']")));
    	
    	wait.until(driver -> !stockHigh.getText().trim().isEmpty());
        
    	expectedHigh = stockHigh.getText().trim();
        
        WebElement stockLow = wait.until(ExpectedConditions.presenceOfElementLocated(
        		By.xpath("//td[@headers='" + stockName + "']/parent::tr/td[@data-ws-symbol-col='" + stockName + "-yearLow']")));
        
        wait.until(driver -> !stockLow.getText().trim().isEmpty());
        
        expectedLow = stockLow.getText().trim();
        
        log.info("Extracted the expected 52 Week High: ", expectedHigh);
        log.info("Extracted the expected 52 Week Low: ", expectedLow);
        report.info("Extracted the expected 52 Week High: " + expectedHigh);
        report.info("Extracted the expected 52 Week Low: " + expectedLow);
    }
        
    public void clickOnStockLink(String stockName) throws InterruptedException {
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	
    	WebElement stock = wait.until(ExpectedConditions.presenceOfElementLocated(
        		By.xpath("//td[@headers='" + stockName + "']/a[contains(text(), '" + stockName + "')]")));
    	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", stock);
    	
    	wait.until(ExpectedConditions.elementToBeClickable(stock));
        Assert.assertTrue(stock.isDisplayed(), stockName + " is not visible on the List");
        report.pass(stockName + " is visible on the List");
        
        log.info("Screenshot taken before retrieving prices.");
        String imgPath = commonUtils.takeScreenshot(driver, "stock_page_before");
        report.pass("Screenshot taken before retrieving prices.", MediaEntityBuilder.createScreenCaptureFromPath(imgPath).build());
        
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", stock);
        commonUtils.switchToNewTab(driver);
        log.info("Switched to new tab");
        report.info("Switched to new tab");
    }

    public void extractActualStockDetails() {
    	log.info("Stock Details page is loaded.");
        report.info("Stock Details page is loaded.");
        
    	WebElement high = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(@id, 'week52highVal')]")));
        WebElement low = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(@id, 'week52lowVal')]")));

        wait.until(driver -> !high.getText().trim().isEmpty());
        wait.until(driver -> !low.getText().trim().isEmpty());

        actualHigh = high.getText().trim();
        actualLow = low.getText().trim();

        log.info("Extracted the actual 52 Week High: ", actualHigh);
        log.info("Extracted the actual 52 Week Low: ", actualLow);
        report.info("Extracted the actual 52 Week High: " + actualHigh);
        report.info("Extracted the actual 52 Week Low: " + actualLow);
        
        log.info("Screenshot taken after retrieving prices.");        
        String imgPath = commonUtils.takeScreenshot(driver, "stock_page_after");
        report.pass("Screenshot taken after retrieving prices.", MediaEntityBuilder.createScreenCaptureFromPath(imgPath).build());

    }
    
    public void validateStockDetails() {
        Assert.assertEquals(actualHigh, expectedHigh, "Mismatch in 52 Week High values");
        Assert.assertEquals(actualLow, expectedLow, "Mismatch in 52 Week Low values");
        log.info("52 Week High and Low values are Matched");
        report.pass("52 Week High and Low values are Matched");
    }

    
}