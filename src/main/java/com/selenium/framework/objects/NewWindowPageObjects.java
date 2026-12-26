package com.selenium.framework.objects;

import org.openqa.selenium.By;

/**
 * Page Objects (locators only) for the newly opened tab/window ({@code /windows/new}).
 * Action methods live separately in {@code com.selenium.framework.pages.NewWindowPage}.
 */
public final class NewWindowPageObjects {

    public static final String PAGE_PATH = "/windows/new";

    public static final By PAGE_HEADING = By.cssSelector("div.example h3");

    private NewWindowPageObjects() {
        // Locator container only
    }
}

