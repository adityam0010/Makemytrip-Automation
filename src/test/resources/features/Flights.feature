Feature: Flights Search Module
  As a user, I want to search for flights between different cities
  So that I can plan my travel schedule

  Background:
    Given I am on the MakeMyTrip application
    And I handle the login popup if it appears

  @Flights @Smoke
  Scenario: Search flights with valid From and To locations
    # Covers Scenario 6, 9, 10
    When I select the "Flights" menu option
    And I select "One Way" trip type
    And I enter "Delhi" as the Source location
    And I enter "Bengaluru" as the Destination location
    And I select a valid future travel date
    And I click on the Search button
    Then I should be navigated to the "Flight Search Results" page
    And I should see a list of available flights

  @Flights @Negative
  Scenario: Validate error when searching with same Source and Destination
    # Covers Scenario 7
    When I select the "Flights" menu option
    And I enter "Mumbai" as the Source location
    And I enter "Mumbai" as the Destination location
    Then I should see an error message stating source and destination cannot be same

  @Flights @Negative
  Scenario: Search flights without selecting travel date
    # Covers Scenario 8
    When I select the "Flights" menu option
    And I enter "Delhi" as the Source location
    And I enter "Pune" as the Destination location
    And I click on the Search button
    Then I should see a prompt to select a travel date