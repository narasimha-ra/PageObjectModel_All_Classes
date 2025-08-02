Feature: Para Bank AUT Registration
  As a new user
  I want to register on the Para Bank application
  So that I can access my personal banking account

  Scenario: Verify the Registration functionality in Para Bank application
    Given The user opens the Para Bank application and clicks on register button
    When The user enters all required details
    Then The user should see a successful registration message
