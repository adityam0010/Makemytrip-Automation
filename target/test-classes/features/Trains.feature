Feature: Trains Search Module
  As a user, I want to search for trains between stations
  So that I can book rail tickets

  Background:
    Given I am on the MakeMyTrip application
    And I handle the login popup if it appears

  @Trains @Smoke
  Scenario: Navigate to Trains search page
    # Covers Scenario 11
    When I click on the "Trains" icon in the navigation menu
    Then I should see the Trains search interface
    And I should see options for "From", "To", and "Travel Date"

  @Trains @Functional
  Scenario: Search trains with valid From and To stations
    # Covers Scenario 12 & 14
    Given I am on the "Trains" search page
    When I enter "New Delhi" as the From station
    And I enter "Kanpur" as the To station
    And I select a valid travel date
    And I click on the Search button
    Then I should be navigated to the "Train Search Results" page
    And I should see a list of available trains

  @Trains @Negative
  Scenario: Search trains without selecting travel date
    # Covers Scenario 13
    Given I am on the "Trains" search page
    When I enter "New Delhi" as the From station
    And I enter "Kanpur" as the To station
    And I click on the Search button
    Then I should remain on the search page or see a date selection prompt