package com.selenium.framework.pages;

import com.selenium.framework.objects.JavaScriptAlertsPageObjects;
import com.selenium.framework.utils.WaitUtil;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;

/**
 * Page Methods (actions and queries) for the JavaScript Alerts page.
 * All locators are defined separately in {@link JavaScriptAlertsPageObjects}.
 */
public class JavaScriptAlertsPage extends BasePage {

    public JavaScriptAlertsPage(WebDriver driver) {
        super(driver);
    }

    public JavaScriptAlertsPage open() {
        navigateToPath(JavaScriptAlertsPageObjects.PAGE_PATH);
        findVisible(JavaScriptAlertsPageObjects.PAGE_HEADING);
        return this;
    }

    public String triggerAndAcceptAlert() {
        click(JavaScriptAlertsPageObjects.JS_ALERT_BUTTON);
        Alert alert = WaitUtil.waitForAlert(driver);
        String message = alert.getText();
        alert.accept();
        return message;
    }

    public String triggerConfirm(boolean accept) {
        click(JavaScriptAlertsPageObjects.JS_CONFIRM_BUTTON);
        Alert alert = WaitUtil.waitForAlert(driver);
        String message = alert.getText();
        if (accept) {
            alert.accept();
        } else {
            alert.dismiss();
        }
        return message;
    }

    public String triggerPromptAndAccept(String inputText) {
        click(JavaScriptAlertsPageObjects.JS_PROMPT_BUTTON);
        Alert alert = WaitUtil.waitForAlert(driver);
        String message = alert.getText();
        alert.sendKeys(inputText);
        alert.accept();
        return message;
    }

    public String getResultText() {
        return getText(JavaScriptAlertsPageObjects.RESULT_TEXT);
    }
}

