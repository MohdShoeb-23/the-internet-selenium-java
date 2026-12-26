package com.selenium.tests;

import com.selenium.framework.pages.JavaScriptAlertsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Bonus Selenium showcase covering native browser Alert, Confirm, and Prompt dialogs.
 */
public class JavaScriptAlertsTest extends BaseTest {

    @Test(groups = {"smoke", "regression", "alerts"},
            description = "Verify accepting a JavaScript Alert updates the result message")
    public void shouldAcceptJsAlert() {
        JavaScriptAlertsPage alertsPage = new JavaScriptAlertsPage(getDriver()).open();

        String alertText = alertsPage.triggerAndAcceptAlert();

        Assert.assertEquals(alertText, "I am a JS Alert");
        Assert.assertEquals(alertsPage.getResultText(), "You successfully clicked an alert");
    }

    @Test(groups = {"regression", "alerts"},
            description = "Verify accepting and dismissing a JavaScript Confirm dialog")
    public void shouldHandleJsConfirmAcceptAndDismiss() {
        JavaScriptAlertsPage alertsPage = new JavaScriptAlertsPage(getDriver()).open();

        String confirmTextOk = alertsPage.triggerConfirm(true);
        Assert.assertEquals(confirmTextOk, "I am a JS Confirm");
        Assert.assertEquals(alertsPage.getResultText(), "You clicked: Ok");

        String confirmTextCancel = alertsPage.triggerConfirm(false);
        Assert.assertEquals(confirmTextCancel, "I am a JS Confirm");
        Assert.assertEquals(alertsPage.getResultText(), "You clicked: Cancel");
    }

    @Test(groups = {"regression", "alerts"},
            description = "Verify sending input to a JavaScript Prompt dialog")
    public void shouldSubmitTextToJsPrompt() {
        JavaScriptAlertsPage alertsPage = new JavaScriptAlertsPage(getDriver()).open();
        String message = "Selenium Java CI";

        String promptText = alertsPage.triggerPromptAndAccept(message);

        Assert.assertEquals(promptText, "I am a JS prompt");
        Assert.assertEquals(alertsPage.getResultText(), "You entered: " + message);
    }
}

