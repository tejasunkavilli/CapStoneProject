Feature: OrangeHRM Forgot Password Module

  Background:
    Given user is on OrangeHRM login page

  Scenario: Verify forgot password link navigation
    When user clicks on forgot password link
    Then user should be navigated to reset password page

  Scenario: Reset password with valid username
    When user clicks on forgot password link
    And user enters reset username "Admin"
    And user clicks reset password button
    Then reset password success message should be displayed

  Scenario: Reset password with invalid username
    When user clicks on forgot password link
    And user enters reset username "InvalidUser"
    And user clicks reset password button
    Then reset password error message should be displayed

  Scenario: Verify success message after reset
    When user clicks on forgot password link
    And user enters reset username "Admin"
    And user clicks reset password button
    Then reset password success message should be displayed
