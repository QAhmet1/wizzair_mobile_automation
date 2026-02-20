@flight_search @infinite_scroll
Feature: Flight Search with Infinite Scroll

  Scenario: Search flights and verify infinite scroll loads results
    Given I am on the Wizz Air home page
    When I search for flights from "LTN" to "BUD"
    And I wait for search results to load
    And I scroll down to load more flights 5 times
    Then I should see at least 10 flights in the results

  Scenario: Find specific flight in search results with infinite scroll
    Given I am on the Wizz Air home page
    When I search for flights from "LTN" to "BUD"
    And I wait for search results to load
    And I scroll down to load more flights 10 times
    Then I should see flight "W61234" in the results
    When I select flight "W61234" from the search results

