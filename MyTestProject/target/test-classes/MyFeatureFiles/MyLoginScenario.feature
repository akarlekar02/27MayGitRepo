Feature: Login Functionality

  Background:
    Given User launches the application

  @SmokeTest
  Scenario Outline: Validate login with valid credentials
    Given User is on login page
    When User enters username "<username>"
    And User enters password "<password>"
    And User clicks on Login button
    Then User should navigate to Dashboard page

    Examples:
      | username      | password   |
      | Admin         | admin123   |