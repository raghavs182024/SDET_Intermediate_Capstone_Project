package utils;

import base.BaseClass;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class commonUtils extends BaseClass {
    public static String takeScreenshot(WebDriver driver, String fileName) {
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String filePath = System.getProperty("user.dir") + "\\src\\test\\resources\\screenshots\\" + fileName +".png";
        try {
            FileHandler.copy(screenshot, new File(filePath));
            return filePath;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public static void switchToNewTab(WebDriver driver) throws InterruptedException {
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        Thread.sleep(1000);
        driver.switchTo().window(tabs.get(tabs.size() - 1));
    }
}
