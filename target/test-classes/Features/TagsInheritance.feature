@MainDetails
Feature: Verify title and Header of the login Page

  @Title @MainDetails
  Scenario: Verifying the title of the login page
    Given user is on Para bank login page
    When user enters the login credentials
    Then user verifies the title of the page

  @Header @MainDetails
  Scenario: Verifying the header of the login page
    Given user is on Para bank login page
    When user enters the login credentials
    Then user verifies the header of the page
