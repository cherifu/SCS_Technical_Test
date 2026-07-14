package com.scs.test.steps;

import com.scs.test.pages.LoginPage;
import net.serenitybdd.annotations.Step;

/**
 * Step library encapsulating login-related actions.
 * Uses the LoginPage page object to interact with the UI.
 */
public class LoginSteps {

    LoginPage loginPage;

    @Step("Open the login page")
    public void openLoginPage() {
        loginPage.open();
    }

    @Step("Enter username: {0}")
    public void enterUsername(String username) {
        loginPage.enterUsername(username);
    }

    @Step("Click the login button")
    public void clickLoginButton() {
        loginPage.clickLoginButton();
    }

    @Step("Enter password")
    public void enterPassword(String password) {
        loginPage.enterPassword(password);
    }

    @Step("Click the sign in button")
    public void clickSignInButton() {
        loginPage.clickSignInButton();
    }

    @Step("Login as user: {0}")
    public void loginAs(String username, String password) {
        loginPage.loginAs(username, password);
    }
}
