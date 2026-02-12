Feature: Home Page and Navigation
  As a user, I want to view the main dashboard and navigate between modules
  So that I can access different travel services

  @HomePage @Smoke
  Scenario: Verify MakeMyTrip home page loads and handles popup
    # Covers Scenario 1 & 2
    Given I launch the MakeMyTrip application
    Then I should see the official logo
    And I should see the login popup handle itself automatically if present

  @HomePage @Functional
  Scenario: Verify presence of main travel options
    # Covers Scenario 3
    Given I am on the MakeMyTrip home page
    Then I should see the "Flights" navigation option
    And I should see the "Hotels" navigation option
    And I should see the "Trains" navigation option

  @HomePage @Functional
  Scenario: Verify search input fields are present
    # Covers Scenario 4 & 5
    Given I am on the "Flights" tab
    Then I should see the "From" location input field
    And I should see the "To" location input field
    And I should see the "Departure" date picker

  @Navigation @Regression
  Scenario Outline: Verify navigation between different modules
    # Covers Scenario 26
    Given I am on the MakeMyTrip home page
    When I click on the "<Module>" icon
    Then I should be navigated to the "<Module>" specific page
    And the URL should contain "<UrlFragment>"

    Examples:
      | Module  | UrlFragment |
      | Flights | flights     |
      | Hotels  | hotels      |
      | Trains  | rail        |