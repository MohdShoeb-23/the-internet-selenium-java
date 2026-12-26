package com.selenium.framework.objects;

import org.openqa.selenium.By;

/**
 * Page Objects (locators only) for the JavaScript Alerts page ({@code /javascript_alerts}).
 * Action methods live separately in {@code com.selenium.framework.pages.JavaScriptAlertsPage}.
 */
public final class JavaScriptAlertsPageObjects {

    public static final String PAGE_PATH = "/javascript_alerts";

    public static final By PAGE_HEADING = By.cssSelector("div.example h3");
    public static final By JS_ALERT_BUTTON = By.cssSelector("button[onclick='jsAlert()']");
    public static final By JS_CONFIRM_BUTTON = By.cssSelector("button[onclick='jsConfirm()']");
    public static final By JS_PROMPT_BUTTON = By.cssSelector("button[onclick='jsPrompt()']");
    public static final By RESULT_TEXT = By.id("result");

    private JavaScriptAlertsPageObjects() {
        // Locator container only
    }
}

