package com.selenium.tests;

import com.selenium.framework.config.ConfigReader;
import com.selenium.framework.pages.LoginPage;
import com.selenium.framework.pages.MultipleWindowsPage;
import com.selenium.framework.pages.NewWindowPage;
import com.selenium.framework.pages.SecureAreaPage;
import com.selenium.framework.utils.ScreenshotUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.nio.file.Path;

/**
 * Test suite demonstrating full-viewport screenshots, Selenium 4 element screenshots,
 * and multi-tab screenshot capture with PNG integrity verification.
 */
public class ScreenshotTest extends BaseTest {

    @Test(groups = {"smoke", "regression", "screenshots"},
            description = "Verify full-page screenshot of Login page is saved as a valid PNG")
    public void shouldCaptureFullPageScreenshot() {
        LoginPage loginPage = new LoginPage(getDriver()).open();

        Path screenshot = loginPage.takeScreenshot("login_page_full");

        Assert.assertTrue(ScreenshotUtil.isValidPng(screenshot),
                "Expected a non-empty valid PNG file at: " + screenshot);
    }

    @Test(groups = {"regression", "screenshots"},
            description = "Verify Selenium 4 element-level screenshots of login form and flash banner")
    public void shouldCaptureElementScreenshots() {
        LoginPage loginPage = new LoginPage(getDriver()).open();
        Path formScreenshot = loginPage.captureLoginFormScreenshot("login_form_element");
        Assert.assertTrue(ScreenshotUtil.isValidPng(formScreenshot),
                "Expected valid PNG for login form element screenshot: " + formScreenshot);

        SecureAreaPage secureArea = loginPage.loginExpectingSuccess(
                ConfigReader.getTestUsername(),
                ConfigReader.getTestPassword());
        Path bannerScreenshot = secureArea.captureFlashBannerScreenshot("secure_flash_banner");
        Assert.assertTrue(ScreenshotUtil.isValidPng(bannerScreenshot),
                "Expected valid PNG for flash banner element screenshot: " + bannerScreenshot);
    }

    @Test(groups = {"regression", "screenshots", "tabs"},
            description = "Verify distinct screenshots can be captured across parent and newly opened tabs")
    public void shouldCaptureScreenshotsAcrossMultipleTabs() {
        MultipleWindowsPage parentPage = new MultipleWindowsPage(getDriver()).open();
        String parentHandle = parentPage.getCurrentWindowHandle();

        Path parentShot = parentPage.takeScreenshot("tab_parent");
        Assert.assertTrue(ScreenshotUtil.isValidPng(parentShot),
                "Expected valid PNG for parent tab screenshot.");

        NewWindowPage childTab = parentPage.clickHereAndSwitchToNewTab();
        Path childShot = childTab.takeScreenshot("tab_child");
        Assert.assertTrue(ScreenshotUtil.isValidPng(childShot),
                "Expected valid PNG for child tab screenshot.");

        childTab.closeTabAndReturnToParent(parentHandle);
        Assert.assertNotEquals(parentShot.getFileName(), childShot.getFileName(),
                "Expected separate screenshot files for parent and child tabs.");
    }
}

