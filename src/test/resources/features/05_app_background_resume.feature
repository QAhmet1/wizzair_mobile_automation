
@state_test
Feature: Application State Management


Scenario: Verify data preservation in Find Booking after app resume
    # --- Navigation ---
Given I navigate to Find Booking section

    # --- Action ---
And I enter "DEMIR" as passenger last name

    # --- Background Logic ---
When I send the app to background for 30 seconds

    # --- Verification ---
Then the last name field should still contain "DEMIR"
And I click "FIND MY BOOKING" button