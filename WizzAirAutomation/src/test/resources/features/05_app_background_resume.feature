@app_state @background @resume
Feature: App Background and Resume

  Scenario: Verify data preservation after app background and resume
    Given I am entering passenger details
    And I enter first name "John", last name "Doe", and email "john.doe@test.com"
    When I send the app to background for 30 seconds
    And I resume the app
    Then I should see that the previously entered data is preserved
    And the passenger details form should still contain the entered values

  Scenario: Verify data preservation with default background duration
    Given I am entering passenger details
    And I enter first name "Jane", last name "Smith", and email "jane.smith@test.com"
    When I send the app to background
    And I resume the app
    Then I should see that the previously entered data is preserved

