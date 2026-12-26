package com.selenium.framework.pages;

import com.selenium.framework.objects.NewWindowPageObjects;
import com.selenium.framework.utils.WaitUtil;
import com.selenium.framework.utils.WindowUtil;
import org.openqa.selenium.WebDriver;

/**
 * Page Methods (actions and queries) for the newly opened browser tab/window.
 * All locators are defined separately in {@link NewWindowPageObjects}.
 */
public class NewWindowPage extends BasePage {

    public NewWindowPage(WebDriver driver) {
        super(driver);
    }

    public NewWindowPage waitUntilLoaded() {
        WaitUtil.waitForUrlContains(driver, NewWindowPageObjects.PAGE_PATH);
        WaitUtil.waitForTitleIs(driver, "New Window");
        findVisible(NewWindowPageObjects.PAGE_HEADING);
        return this;
    }

    public String getHeadingText() {
        return getText(NewWindowPageObjects.PAGE_HEADING);
    }

    public String getCurrentWindowHandle() {
        return WindowUtil.getCurrentHandle(driver);
    }

    public MultipleWindowsPage switchBackToParent(String parentHandle) {
        WindowUtil.switchToWindow(driver, parentHandle);
        return new MultipleWindowsPage(driver);
    }

    public MultipleWindowsPage closeTabAndReturnToParent(String parentHandle) {
        WindowUtil.closeCurrentTabAndSwitchTo(driver, parentHandle);
        return new MultipleWindowsPage(driver);
    }
}

