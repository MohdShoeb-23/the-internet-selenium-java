package com.selenium.framework.objects;

import org.openqa.selenium.By;

/**
 * Page Objects (locators only) for the Secure Area page ({@code /secure}).
 * Action methods live separately in {@code com.selenium.framework.pages.SecureAreaPage}.
 */
public final class SecureAreaPageObjects {

    public static final String PAGE_PATH = "/secure";

    public static final By PAGE_HEADING = By.cssSelector("div.example h2");
    public static final By SUB_HEADING = By.cssSelector("div.example h4.subheader");
    public static final By FLASH_MESSAGE = By.id("flash");
    public static final By LOGOUT_BUTTON = By.cssSelector("a[href='/logout']");

    private SecureAreaPageObjects() {
        // Locator container only
    }
}

