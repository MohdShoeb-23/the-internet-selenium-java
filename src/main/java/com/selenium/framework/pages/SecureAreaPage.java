package com.selenium.framework.pages;

import com.selenium.framework.objects.SecureAreaPageObjects;
import com.selenium.framework.utils.WaitUtil;
import org.openqa.selenium.WebDriver;

import java.nio.file.Path;

/**
 * Page Methods (actions and queries) for the Secure Area page.
 * All locators are defined separately in {@link SecureAreaPageObjects}.
 */
public class SecureAreaPage extends BasePage {

    public SecureAreaPage(WebDriver driver) {
        super(driver);
    }

    public SecureAreaPage openDirectly() {
        navigateToPath(SecureAreaPageObjects.PAGE_PATH);
        return this;
    }

    public SecureAreaPage waitUntilLoaded() {
        WaitUtil.waitForUrlContains(driver, SecureAreaPageObjects.PAGE_PATH);
        findVisible(SecureAreaPageObjects.LOGOUT_BUTTON);
        return this;
    }

    public String getHeadingText() {
        return getText(SecureAreaPageObjects.PAGE_HEADING);
    }

    public String getSubHeadingText() {
        return getText(SecureAreaPageObjects.SUB_HEADING);
    }

    public String getFlashMessage() {
        return getText(SecureAreaPageObjects.FLASH_MESSAGE);
    }

    public boolean isLogoutButtonVisible() {
        return isDisplayed(SecureAreaPageObjects.LOGOUT_BUTTON);
    }

    public LoginPage logout() {
        click(SecureAreaPageObjects.LOGOUT_BUTTON);
        return new LoginPage(driver).waitUntilLoaded();
    }

    public Path captureFlashBannerScreenshot(String namePrefix) {
        return takeElementScreenshot(SecureAreaPageObjects.FLASH_MESSAGE, namePrefix);
    }
}

