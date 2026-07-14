package com.scs.test.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;

/**
 * Page Object representing the Home page after successful login.
 */
public class HomePage extends BasePage {

    @FindBy(xpath = "(//span[text()='DEV: Taste of the Ozarks'])[1]")
    private WebElementFacade homePageText;

    @FindBy(xpath = "//span[text()='Contacts']")
    private WebElementFacade contactsTab;

    /**
     * Verify that the home page is displayed by checking for the home page text.
     */
    public boolean isHomePageDisplayed() {
        return homePageText.waitUntilVisible().isVisible();
    }

    /**
     * Wait until the home page is fully loaded.
     */
    public void waitForHomePageToLoad() {
        homePageText.waitUntilVisible();
    }

    /**
     * Navigate to the Contacts tab.
     */
    public void navigateToContacts() {
        contactsTab.waitUntilVisible().click();
    }
}
