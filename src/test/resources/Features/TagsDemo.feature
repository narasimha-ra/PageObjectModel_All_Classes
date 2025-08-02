Feature: Verify title and Header of the login Page

  @Title
  Scenario: Verifying the title of the login page
    Given user is on Para bank login page
    When user enters the login credentials
    Then user veriffies the title of the page

  @Header
  Scenario: Verifying the header of the login page
    Given user is on Para bank login page
    When user enters the login credentials
    Then user veriffies the header of the page
