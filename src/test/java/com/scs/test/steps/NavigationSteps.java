package com.scs.test.steps;

import com.scs.test.pages.ContactsPage;
import com.scs.test.pages.HomePage;
import net.serenitybdd.annotations.Step;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Step library encapsulating navigation and verification actions.
 * Uses HomePage and ContactsPage page objects.
 */
public class NavigationSteps {

    HomePage homePage;
    ContactsPage contactsPage;

    @Step("Verify the home page is displayed")
    public void verifyHomePageIsDisplayed() {
        homePage.waitForHomePageToLoad();
        assertThat(homePage.isHomePageDisplayed())
                .as("Home page should be displayed after login")
                .isTrue();
    }

    @Step("Navigate to the Contacts tab")
    public void navigateToContacts() {
        homePage.navigateToContacts();
    }

    @Step("Verify the Contacts page is displayed")
    public void verifyContactsPageIsDisplayed() {
        contactsPage.waitForContactsPageToLoad();
        assertThat(contactsPage.isContactsPageDisplayed())
                .as("Contacts page should be displayed")
                .isTrue();
    }
}
