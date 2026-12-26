package com.selenium.framework.pages;

import com.selenium.framework.objects.MultipleWindowsPageObjects;
import com.selenium.framework.utils.WindowUtil;
import org.openqa.selenium.WebDriver;

import java.util.Set;

/**
 * Page Methods (actions and queries) for the Multiple Windows page.
 * All locators are defined separately in {@link MultipleWindowsPageObjects}.
 */
public class MultipleWindowsPage extends BasePage {

    public MultipleWindowsPage(WebDriver driver) {
        super(driver);
    }

    public MultipleWindowsPage open() {
        navigateToPath(MultipleWindowsPageObjects.PAGE_PATH);
        findVisible(MultipleWindowsPageObjects.CLICK_HERE_LINK);
        return this;
    }

    public String getHeadingText() {
        return getText(MultipleWindowsPageObjects.PAGE_HEADING);
    }

    /**
     * Clicks the "Click Here" link, waits for the new tab to open, switches focus to it,
     * and returns the {@link NewWindowPage} object bound to the new tab.
     */
    public NewWindowPage clickHereAndSwitchToNewTab() {
        Set<String> handlesBefore = driver.getWindowHandles();
        click(MultipleWindowsPageObjects.CLICK_HERE_LINK);
        WindowUtil.switchToNewTab(driver, handlesBefore);
        return new NewWindowPage(driver).waitUntilLoaded();
    }

    public String getCurrentWindowHandle() {
        return WindowUtil.getCurrentHandle(driver);
    }

    public int getOpenWindowCount() {
        return WindowUtil.getWindowCount(driver);
    }
}

