@deep_link @permissions
Feature: Deep Link + First Launch + Permissions

  Scenario: Launch app via Deep Link and verify Flight Details
    Given I launch the Wizz Air app via deep link "wizzair://booking/select-flight/LTN/BUD/2026-06-15/null/1/0/0/null"
    And I handle all system permission popups
    Then I should see the flight details screen for "LTN - BUD"

#  Scenario: Launch app with flight deep link by route and date
#    Given I launch the app with flight deep link from "LTN" to "BUD" on "2026-06-15"
#    And I handle all system permission popups
#    Then I should see departure city "LTN" and arrival city "BUD"

  Scenario: Launch app with flight deep link by route and date
    Given I launch the app with flight deep link from "LTN" to "BUD" on "2026-06-15"
    And I handle all system permission popups
    Then I should see departure city "LTN" and arrival city "BUD"

