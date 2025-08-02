Feature: To check the login functionality for each user through Scenario Outline

  Scenario Outline: Successful login with multiple sets of valid credentials
    Given User is on Para bank login page
    When User enters the "<username>" and "<password>" credentials
    Then User checks for the title of the page
    And User logs out from the application

    Examples: 
      | username | password      |
      | Srinivas | Srinivas@9007 |
      | Laxmi    | Laxmi@1122    |