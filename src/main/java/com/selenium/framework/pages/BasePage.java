package com.selenium.framework.pages;

import com.selenium.framework.config.ConfigReader;
import com.selenium.framework.utils.ScreenshotUtil;
import com.selenium.framework.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.nio.file.Path;

/**
 * Shared base class for all Page Methods classes.
 * Encapsulates common browser interactions backed by explicit waits.
 */
public abstract class BasePage {

    protected final WebDriver driver;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
    }

    protected void navigateToPath(String path) {
        driver.get(ConfigReader.getBaseUrl() + path);
    }

    protected WebElement findVisible(By locator) {
        return WaitUtil.waitForVisible(driver, locator);
    }

    protected void click(By locator) {
        WaitUtil.waitForClickable(driver, locator).click();
    }

    protected void type(By locator, String text) {
        WebElement element = findVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return findVisible(locator).getText().trim();
    }

    protected boolean isDisplayed(By locator) {
        return findVisible(locator).isDisplayed();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public Path takeScreenshot(String namePrefix) {
        return ScreenshotUtil.capturePageScreenshot(driver, namePrefix);
    }

    public Path takeElementScreenshot(By locator, String namePrefix) {
        WebElement element = findVisible(locator);
        return ScreenshotUtil.captureElementScreenshot(element, namePrefix);
    }
}

