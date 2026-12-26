package com.selenium.framework.pages;

import com.selenium.framework.objects.LoginPageObjects;
import com.selenium.framework.utils.WaitUtil;
import org.openqa.selenium.WebDriver;

import java.nio.file.Path;

/**
 * Page Methods (actions and queries) for the Login page.
 * All locators are defined separately in {@link LoginPageObjects}.
 */
public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        navigateToPath(LoginPageObjects.PAGE_PATH);
        findVisible(LoginPageObjects.LOGIN_FORM);
        return this;
    }

    public LoginPage waitUntilLoaded() {
        WaitUtil.waitForUrlContains(driver, LoginPageObjects.PAGE_PATH);
        findVisible(LoginPageObjects.LOGIN_FORM);
        return this;
    }

    public String getHeadingText() {
        return getText(LoginPageObjects.PAGE_HEADING);
    }

    public LoginPage enterUsername(String username) {
        type(LoginPageObjects.USERNAME_INPUT, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(LoginPageObjects.PASSWORD_INPUT, password);
        return this;
    }

    public void clickLoginButton() {
        click(LoginPageObjects.LOGIN_BUTTON);
    }

    /**
     * Submits valid credentials and returns the resulting {@link SecureAreaPage}.
     */
    public SecureAreaPage loginExpectingSuccess(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        return new SecureAreaPage(driver).waitUntilLoaded();
    }

    /**
     * Submits credentials expected to fail authentication and stays on {@link LoginPage}.
     */
    public LoginPage loginExpectingFailure(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        findVisible(LoginPageObjects.FLASH_MESSAGE);
        return this;
    }

    public String getFlashMessage() {
        return getText(LoginPageObjects.FLASH_MESSAGE);
    }

    public boolean isLoginFormVisible() {
        return isDisplayed(LoginPageObjects.LOGIN_FORM);
    }

    public Path captureLoginFormScreenshot(String namePrefix) {
        return takeElementScreenshot(LoginPageObjects.LOGIN_FORM, namePrefix);
    }
}

