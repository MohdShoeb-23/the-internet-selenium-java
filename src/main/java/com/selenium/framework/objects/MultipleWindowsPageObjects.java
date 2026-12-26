package com.selenium.framework.objects;

import org.openqa.selenium.By;

/**
 * Page Objects (locators only) for the Multiple Windows page ({@code /windows}).
 * Action methods live separately in {@code com.selenium.framework.pages.MultipleWindowsPage}.
 */
public final class MultipleWindowsPageObjects {

    public static final String PAGE_PATH = "/windows";

    public static final By PAGE_HEADING = By.cssSelector("div.example h3");
    public static final By CLICK_HERE_LINK = By.cssSelector("a[href='/windows/new']");

    private MultipleWindowsPageObjects() {
        // Locator container only
    }
}

