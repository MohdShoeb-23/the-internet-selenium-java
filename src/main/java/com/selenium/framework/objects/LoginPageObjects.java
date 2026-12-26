package com.selenium.framework.objects;

import org.openqa.selenium.By;

/**
 * Page Objects (locators only) for the Login page ({@code /login}).
 * Action methods live separately in {@code com.selenium.framework.pages.LoginPage}.
 */
public final class LoginPageObjects {

    public static final String PAGE_PATH = "/login";

    public static final By PAGE_HEADING = By.cssSelector("div.example h2");
    public static final By LOGIN_FORM = By.id("login");
    public static final By USERNAME_INPUT = By.id("username");
    public static final By PASSWORD_INPUT = By.id("password");
    public static final By LOGIN_BUTTON = By.cssSelector("button[type='submit']");
    public static final By FLASH_MESSAGE = By.id("flash");

    private LoginPageObjects() {
        // Locator container only
    }
}

