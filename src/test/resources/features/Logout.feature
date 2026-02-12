Feature: Logout functionality

  Scenario: Verify logout functionality
    Given user is logged into OrangeHRM
    When user logs out from the application
    Then user should be redirected to login page

  Scenario: Verify session termination after logout
    Given user is logged into OrangeHRM
    When user logs out from the application
    And user navigates back using browser
    Then user should remain on login page
