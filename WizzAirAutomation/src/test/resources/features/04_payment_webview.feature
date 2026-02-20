@payment @webview @e2e
Feature: Payment Inside a WebView

  Scenario: Complete payment flow with WebView form
    Given I proceed to the payment step
    Then I should see the payment form in a WebView
    When I fill in the payment form with card number "4111111111111111", cardholder "John Doe", expiry "12/25", and CVV "123"
    And I submit the payment
    Then I should return to the native app context
    And I should see payment confirmation

  Scenario: End-to-end payment completion
    Given I proceed to the payment step
    When I complete the payment with card number "4111111111111111", cardholder "John Doe", expiry "12/25", and CVV "123"
    Then I should see payment confirmation

