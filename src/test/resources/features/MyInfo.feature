Feature: OrangeHRM My Info Module

  Scenario: Verify My Info page access
    Given user is logged into OrangeHRM
    When user navigates to My Info page
    Then My Info page should be displayed

  Scenario: Update personal details
    Given user is on My Info page
    When user updates personal details
    Then personal details should be updated successfully

  Scenario: Update contact details
    Given user is on My Info page
    When user updates contact details
    Then contact details should be updated successfully

  Scenario: Save and verify updated information
    Given user is on My Info page
    When user saves My Info changes
    Then updated information should be displayed
