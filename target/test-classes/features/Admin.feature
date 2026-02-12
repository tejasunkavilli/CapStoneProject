Feature: OrangeHRM Admin Module

  Background:
    Given user is logged into OrangeHRM
    And user is on Admin page

  Scenario: Verify Admin page access after login
    Then Admin page should be displayed

  Scenario: Search user by username
    When user searches for username "Admin"
    Then search results should be displayed

  Scenario: Add a new user with valid details
    When user clicks on Add button
    And user enters new user details
    And user saves the user
    Then new user should be added successfully

  Scenario: Edit existing user details
    When user edits an existing user
    And user saves the changes
    Then user details should be updated

  Scenario: Delete an existing user
    When user deletes an existing user
    Then user should be deleted successfully
