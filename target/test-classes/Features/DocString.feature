Feature: Search for a line in Google page

  Background: 
    Given user is on google home page

  Scenario: Verify Fill functionality in search form
    When user fills in "search" with
      """
      Test Automation using selenium and cucumber
      """
