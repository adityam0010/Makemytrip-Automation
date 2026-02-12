Feature: Search Results Processing and Details
  As a user, I want to filter, sort, and select travel options
  So that I can find the best deal for my trip

  Background:
    Given I have performed a valid search for "Flights"
    And I am on the Search Results page

  @Filters @Functional
  Scenario: Apply price filter and verify results
    # Covers Scenario 19
    When I select a price range filter "Under ₹ 5000"
    Then I should see only flight results with price less than 5000

  @Filters @Functional
  Scenario: Apply rating filter and verify results
    # Covers Scenario 20
    When I select a user rating filter "4 Star & above"
    Then I should see only results with a rating of 4 or higher

  @Sorting @Functional
  Scenario: Sort search results by price
    # Covers Scenario 21
    When I click on the "Price" sort option
    And I select "Low to High"
    Then I should see the results sorted by price in ascending order

  @Filters @Regression
  Scenario: Clear applied filters and verify results reset
    # Covers Scenario 22
    Given I have applied a "Non-Stop" filter
    When I click on the "Clear Filters" button
    Then I should see all flight results without restrictions

  @Details @Regression
  Scenario: Select a result and verify details
    # Covers Scenario 23, 24, 25
    When I click on the first available result
    And I switch to the new window or tab
    Then I should see the "Details" page
    And I should see the "Fare Details" or total price section
    And I should see the "Book Now" button