@booking @price_change
Feature: Price Change During Booking

  Scenario: Handle price change modal during booking flow
    Given I proceed to the booking page
    When a price change modal appears
    Then I should see the price change modal
    When I accept the price change
    Then the booking flow should continue

  Scenario: Continue booking after price change
    Given I proceed to the booking page
    When a price change modal appears
    And I accept the price change
    And I enter passenger details:
      | firstName | lastName | email              | phone      |
      | John      | Doe      | john.doe@test.com | 1234567890 |
    Then the booking flow should continue

