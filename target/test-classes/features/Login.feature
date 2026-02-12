Feature: OrangeHRM Login Module

  Background:
    Given user is on OrangeHRM login page

  Scenario: Login with valid username and password
    When user enters username "Admin" and password "admin123"
    Then user should be logged in successfully

  Scenario: Login with invalid username
    When user enters username "InvalidUser" and password "admin123"
    Then invalid login error message should be displayed

  Scenario: Login with invalid password
    When user enters username "Admin" and password "wrong123"
    Then invalid login error message should be displayed

  Scenario: Login with blank credentials
    When user enters username "" and password ""
    Then required field validation message should be displayed

  Scenario: Verify all UI elements on Login page
   Then all mandatory login page UI elements should be visible


  Scenario: Verify error message for invalid login
    When user enters username "Admin" and password "invalid"
    Then invalid login error message should be displayed
