package com.selenium.framework.utils;

import org.openqa.selenium.WebDriver;

import java.util.Set;

/**
 * Helper utilities for switching, tracking, and closing browser tabs/windows cleanly.
 */
public final class WindowUtil {

    private WindowUtil() {
        // Utility class
    }

    public static String getCurrentHandle(WebDriver driver) {
        return driver.getWindowHandle();
    }

    public static int getWindowCount(WebDriver driver) {
        return driver.getWindowHandles().size();
    }

    /**
     * Waits until a new window/tab appears beyond the known handles and switches focus to it.
     *
     * @return the window handle of the newly switched tab
     */
    public static String switchToNewTab(WebDriver driver, Set<String> existingHandles) {
        WaitUtil.waitForWindowCount(driver, existingHandles.size() + 1);

        for (String handle : driver.getWindowHandles()) {
            if (!existingHandles.contains(handle)) {
                driver.switchTo().window(handle);
                return handle;
            }
        }

        throw new IllegalStateException("Expected a new browser tab/window, but none was found.");
    }

    /**
     * Switches focus to a specific window handle.
     */
    public static void switchToWindow(WebDriver driver, String windowHandle) {
        driver.switchTo().window(windowHandle);
    }

    /**
     * Closes the currently focused tab/window and switches focus back to the target handle.
     */
    public static void closeCurrentTabAndSwitchTo(WebDriver driver, String targetHandle) {
        driver.close();
        driver.switchTo().window(targetHandle);
    }
}

