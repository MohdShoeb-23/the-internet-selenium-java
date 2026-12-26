package com.selenium.tests;

import com.selenium.framework.pages.MultipleWindowsPage;
import com.selenium.framework.pages.NewWindowPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test suite verifying browser tab/window opening, switching, state retention,
 * and clean child-tab closure.
 */
public class MultipleTabsTest extends BaseTest {

    @Test(groups = {"smoke", "regression", "tabs"},
            description = "Verify clicking 'Click Here' opens a new tab and switching focuses it")
    public void shouldOpenAndSwitchToNewTab() {
        MultipleWindowsPage parentPage = new MultipleWindowsPage(getDriver()).open();
        String parentHandle = parentPage.getCurrentWindowHandle();
        Assert.assertEquals(parentPage.getOpenWindowCount(), 1,
                "Expected exactly 1 open tab before clicking link.");

        NewWindowPage childTab = parentPage.clickHereAndSwitchToNewTab();
        String childHandle = childTab.getCurrentWindowHandle();

        Assert.assertNotEquals(childHandle, parentHandle,
                "Child tab handle must differ from parent tab handle.");
        Assert.assertEquals(getDriver().getWindowHandles().size(), 2,
                "Expected 2 open tabs after clicking 'Click Here'.");
        Assert.assertTrue(childTab.getCurrentUrl().contains("/windows/new"),
                "Expected new tab URL to contain /windows/new.");
        Assert.assertEquals(childTab.getPageTitle(), "New Window",
                "Expected new tab title to be 'New Window'.");
        Assert.assertEquals(childTab.getHeadingText(), "New Window",
                "Expected new tab heading text to match.");
    }

    @Test(groups = {"regression", "tabs"},
            description = "Verify switching back to parent tab preserves parent state and closing child tab restores count")
    public void shouldSwitchBackToParentAndCloseChildTab() {
        MultipleWindowsPage parentPage = new MultipleWindowsPage(getDriver()).open();
        String parentHandle = parentPage.getCurrentWindowHandle();

        NewWindowPage childTab = parentPage.clickHereAndSwitchToNewTab();
        Assert.assertEquals(childTab.getHeadingText(), "New Window");

        // Switch back to parent tab without closing child
        MultipleWindowsPage returnedParent = childTab.switchBackToParent(parentHandle);
        Assert.assertEquals(returnedParent.getCurrentWindowHandle(), parentHandle,
                "Expected focus to return to parent tab handle.");
        Assert.assertTrue(returnedParent.getCurrentUrl().contains("/windows"),
                "Parent tab URL should remain /windows.");
        Assert.assertEquals(returnedParent.getHeadingText(), "Opening a new window",
                "Parent tab content should remain intact.");
        Assert.assertEquals(returnedParent.getOpenWindowCount(), 2,
                "Child tab should still be open before explicit close.");

        // Switch to child tab again, close it cleanly, and return to parent
        getDriver().switchTo().window(
                getDriver().getWindowHandles().stream()
                        .filter(h -> !h.equals(parentHandle))
                        .findFirst()
                        .orElseThrow());

        MultipleWindowsPage finalParent = new NewWindowPage(getDriver())
                .closeTabAndReturnToParent(parentHandle);

        Assert.assertEquals(finalParent.getOpenWindowCount(), 1,
                "Expected only 1 open tab after closing the child tab.");
        Assert.assertEquals(finalParent.getCurrentWindowHandle(), parentHandle,
                "Expected active handle to be the original parent tab.");
    }
}

