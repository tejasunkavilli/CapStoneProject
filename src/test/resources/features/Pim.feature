Feature: OrangeHRM PIM Module

  Background:
    Given user is logged into OrangeHRM
    And user is on PIM page

  Scenario: Add a new employee
    When user adds a new employee
    Then employee should be added successfully

  Scenario: Search employee by ID
    When user searches employee by ID "0001"
    Then employee search results should be displayed

  Scenario: Edit employee details
    When user edits employee details
    Then employee details should be updated


  Scenario: Delete employee record
    When user deletes employee record
    Then employee record should be deleted successfully
