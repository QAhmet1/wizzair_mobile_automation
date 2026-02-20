Feature: Wizz Air Flight Booking Scenarios

  @Scenario1
  Scenario: Launch app via Deep Link and verify Flight Details
    Given I launch the Wizz Air app via deep link "https://wizzair.com/en-gb/flights/W61234"
    And I handle all system permission popups
    Then I should see the flight details screen for "W61234"