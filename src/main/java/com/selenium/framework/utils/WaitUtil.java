package com.selenium.framework.utils;

import com.selenium.framework.config.ConfigReader;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Reusable explicit wait utilities built on {@link WebDriverWait}.
 * Eliminates flaky hard-coded sleeps across all page methods.
 */
public final class WaitUtil {

    private WaitUtil() {
        // Utility class
    }

    public static WebDriverWait getWait(WebDriver driver) {
        return new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWaitSeconds()));
    }

    public static WebElement waitForVisible(WebDriver driver, By locator) {
        return getWait(driver).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForClickable(WebDriver driver, By locator) {
        return getWait(driver).until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static boolean waitForUrlContains(WebDriver driver, String urlFragment) {
        return getWait(driver).until(ExpectedConditions.urlContains(urlFragment));
    }

    public static boolean waitForTitleIs(WebDriver driver, String expectedTitle) {
        return getWait(driver).until(ExpectedConditions.titleIs(expectedTitle));
    }

    public static boolean waitForWindowCount(WebDriver driver, int expectedCount) {
        return getWait(driver).until(ExpectedConditions.numberOfWindowsToBe(expectedCount));
    }

    public static Alert waitForAlert(WebDriver driver) {
        return getWait(driver).until(ExpectedConditions.alertIsPresent());
    }
}

