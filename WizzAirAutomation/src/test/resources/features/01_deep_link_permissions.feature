@deep_link @permissions
Feature: Deep Link + First Launch + Permissions

  Scenario: Launch app via Deep Link and verify Flight Details
    Given I launch the Wizz Air app via deep link "https://wizzair.com/en-gb/flights/W61234"
    And I handle all system permission popups
    Then I should see the flight details screen for "W61234"

  Scenario: Launch app with flight deep link by flight number
    Given I launch the app with flight deep link for flight "W61234"
    And I handle all system permission popups
    Then I should see the flight details screen for "W61234"

  Scenario: Launch app with flight deep link by route and date
    Given I launch the app with flight deep link from "LTN" to "BUD" on "2024-03-15"
    And I handle all system permission popups
    Then I should see departure city "London Luton" and arrival city "Budapest"

