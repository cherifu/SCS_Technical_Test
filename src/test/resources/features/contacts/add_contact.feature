Feature: Add Contact
  As a logged-in user
  I want to navigate to the Contacts section
  So that I can manage my contacts

  @smoke
  Scenario: User logs in and navigates to Contacts
    Given the user is on the login page
    When the user logs in with valid credentials
    Then the home page should be displayed
    When the user navigates to the Contacts tab
    Then the Contacts page should be displayed
