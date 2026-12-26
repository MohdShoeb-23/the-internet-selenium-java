package com.selenium.tests;

import com.selenium.framework.config.ConfigReader;
import com.selenium.framework.pages.LoginPage;
import com.selenium.framework.pages.SecureAreaPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test suite covering Login, Logout, negative authentication cases,
 * and protected route redirection behavior.
 */
public class LoginLogoutTest extends BaseTest {

    @Test(groups = {"smoke", "regression", "auth"},
            description = "Verify valid credentials from .env log the user into the Secure Area")
    public void shouldLoginWithValidCredentials() {
        LoginPage loginPage = new LoginPage(getDriver()).open();
        Assert.assertEquals(loginPage.getHeadingText(), "Login Page",
                "Expected Login Page heading to be visible.");

        SecureAreaPage secureArea = loginPage.loginExpectingSuccess(
                ConfigReader.getTestUsername(),
                ConfigReader.getTestPassword());

        Assert.assertTrue(secureArea.getCurrentUrl().contains("/secure"),
                "Expected URL to contain /secure after login.");
        Assert.assertEquals(secureArea.getHeadingText(), "Secure Area",
                "Expected Secure Area heading after login.");
        Assert.assertTrue(secureArea.getFlashMessage().contains("You logged into a secure area!"),
                "Expected success flash banner after login.");
        Assert.assertTrue(secureArea.isLogoutButtonVisible(),
                "Expected Logout button to be visible inside Secure Area.");
    }

    @Test(groups = {"smoke", "regression", "auth"},
            description = "Verify full Login -> Logout flow and redirect protection on /secure")
    public void shouldLogoutAndBlockProtectedRoute() {
        SecureAreaPage secureArea = new LoginPage(getDriver())
                .open()
                .loginExpectingSuccess(
                        ConfigReader.getTestUsername(),
                        ConfigReader.getTestPassword());

        LoginPage loginAfterLogout = secureArea.logout();

        Assert.assertTrue(loginAfterLogout.getCurrentUrl().contains("/login"),
                "Expected redirect to /login after logout.");
        Assert.assertTrue(loginAfterLogout.getFlashMessage().contains("You logged out of the secure area!"),
                "Expected logout confirmation flash banner.");
        Assert.assertTrue(loginAfterLogout.isLoginFormVisible(),
                "Expected login form to be displayed after logout.");

        // Confirm unauthenticated direct navigation to /secure redirects back to /login
        new SecureAreaPage(getDriver()).openDirectly();
        loginAfterLogout.waitUntilLoaded();
        Assert.assertTrue(loginAfterLogout.getFlashMessage().contains("You must login to view the secure area!"),
                "Expected auth guard message when opening /secure after logout.");
    }

    @Test(groups = {"regression", "auth"},
            description = "Verify invalid username shows an authentication error banner")
    public void shouldShowErrorForInvalidUsername() {
        LoginPage loginPage = new LoginPage(getDriver())
                .open()
                .loginExpectingFailure("invalid_user", ConfigReader.getTestPassword());

        Assert.assertTrue(loginPage.getCurrentUrl().contains("/login"),
                "User should remain on /login for invalid username.");
        Assert.assertTrue(loginPage.getFlashMessage().contains("Your username is invalid!"),
                "Expected invalid username error message.");
    }

    @Test(groups = {"regression", "auth"},
            description = "Verify invalid password shows an authentication error banner")
    public void shouldShowErrorForInvalidPassword() {
        LoginPage loginPage = new LoginPage(getDriver())
                .open()
                .loginExpectingFailure(ConfigReader.getTestUsername(), "WrongPassword123!");

        Assert.assertTrue(loginPage.getCurrentUrl().contains("/login"),
                "User should remain on /login for invalid password.");
        Assert.assertTrue(loginPage.getFlashMessage().contains("Your password is invalid!"),
                "Expected invalid password error message.");
    }

    @Test(groups = {"regression", "auth"},
            description = "Verify submitting empty credentials displays a validation error banner")
    public void shouldShowErrorForEmptyCredentials() {
        LoginPage loginPage = new LoginPage(getDriver())
                .open()
                .loginExpectingFailure("", "");

        Assert.assertTrue(loginPage.getFlashMessage().contains("Your username is invalid!"),
                "Expected error flash message when submitting empty credentials.");
    }
}

