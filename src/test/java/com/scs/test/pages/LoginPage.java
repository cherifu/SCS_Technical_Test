package com.scs.test.pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;

/**
 * Page Object representing the Login page of the application.
 */
@DefaultUrl("https://qa.devtest.reservecloud.com")
public class LoginPage extends BasePage {

    @FindBy(xpath = "//input[contains(@name,'username')]")
    private WebElementFacade usernameInput;

    @FindBy(xpath = "//input[contains(@name,'password')]")
    private WebElementFacade passwordInput;

    @FindBy(xpath = "//button[text()='Log In']")
    private WebElementFacade loginButton;

    @FindBy(xpath = "(//span[text()='Sign in'])[1]")
    private WebElementFacade signInButton;

    /**
     * Enter the username in the username field.
     */
    public void enterUsername(String username) {
        usernameInput.waitUntilVisible().type(username);
    }

    /**
     * Click the initial Log In button on the landing page.
     */
    public void clickLoginButton() {
        loginButton.waitUntilClickable().click();
    }

    /**
     * Enter the password in the password field.
     */
    public void enterPassword(String password) {
        passwordInput.waitUntilVisible().type(password);
    }

    /**
     * Click the Sign In button to submit credentials.
     */
    public void clickSignInButton() {
        signInButton.waitUntilClickable().click();
    }

    /**
     * Perform the full login flow.
     */
    public void loginAs(String username, String password) {
        enterUsername(username);
        clickLoginButton();
        enterPassword(password);
        clickSignInButton();
    }
}
