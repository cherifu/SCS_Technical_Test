package com.scs.test.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;

/**
 * Page Object representing the Contacts page.
 */
public class ContactsPage extends BasePage {

    @FindBy(xpath = "//span[text()='Contacts']")
    private WebElementFacade contactsHeader;

    /**
     * Verify that the Contacts page is displayed.
     */
    public boolean isContactsPageDisplayed() {
        return contactsHeader.waitUntilVisible().isVisible();
    }

    /**
     * Wait for the Contacts page to fully load.
     */
    public void waitForContactsPageToLoad() {
        contactsHeader.waitUntilVisible();
    }
}
