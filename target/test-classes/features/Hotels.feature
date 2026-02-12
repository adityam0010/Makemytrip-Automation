Feature: Hotels Search Module
  As a user, I want to search for hotels in a specific city
  So that I can find accommodation

  Background:
    Given I am on the MakeMyTrip application
    And I handle the login popup if it appears

  @Hotels @Smoke
  Scenario: Navigate to Hotels search page
    # Covers Scenario 15
    When I click on the "Hotels" icon in the navigation menu
    Then I should see the Hotels search interface
    And I should see fields for "City", "Check-in", and "Check-out"

  @Hotels @Functional
  Scenario: Search hotels with valid city and dates
    # Covers Scenario 16 & 18
    Given I am on the "Hotels" search page
    When I select "Goa" as the city or location
    And I select valid Check-in and Check-out dates
    And I select guests configuration as "2 Adults"
    And I click on the Search button
    Then I should be navigated to the "Hotel Search Results" page
    And I should see a list of available hotels

  @Hotels @Negative
  Scenario: Search hotels without selecting dates
    # Covers Scenario 17
    Given I am on the "Hotels" search page
    When I select "Mumbai" as the city or location
    And I clear the Check-in date field
    And I click on the Search button
    Then I should see a validation message to select travel dates