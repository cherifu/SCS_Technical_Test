package com.scs.test.stepdefinitions;

import com.scs.test.steps.LoginSteps;
import com.scs.test.steps.NavigationSteps;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

/**
 * Cucumber step definitions that map Gherkin steps to Serenity step library calls.
 */
public class ContactStepDefinitions {

    @Steps
    LoginSteps loginSteps;

    @Steps
    NavigationSteps navigationSteps;

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        loginSteps.openLoginPage();
    }

    @When("the user logs in with valid credentials")
    public void theUserLogsInWithValidCredentials() {
        // Credentials should be externalized to serenity.conf or environment variables
        String username = System.getProperty("test.username", "");
        String password = System.getProperty("test.password", "");
        loginSteps.loginAs(username, password);
    }

    @Then("the home page should be displayed")
    public void theHomePageShouldBeDisplayed() {
        navigationSteps.verifyHomePageIsDisplayed();
    }

    @When("the user navigates to the Contacts tab")
    public void theUserNavigatesToTheContactsTab() {
        navigationSteps.navigateToContacts();
    }

    @Then("the Contacts page should be displayed")
    public void theContactsPageShouldBeDisplayed() {
        navigationSteps.verifyContactsPageIsDisplayed();
    }
}
