Feature: E2E Flight Booking and Payment Validation

  @e2e @negative_test @price_change
  Scenario: Verify payment failure with invalid credit card details
    # --- Flight Selection ---
    When I select the first available flight from the list
    And I handle the price change notification if it appears
    And I select the "Travel Light" fare option
    And I proceed by clicking the next button

    # --- Add-ons & Services (Skip Flow) ---
    And I decline the Wizz Discount Club offer
    And I select "No" for special assistance
    And I proceed by clicking the next button
    And I select a small checked-in bag
    And I proceed by clicking the next button
    And I confirm cabin baggage selection
    And I proceed by clicking the next button
    And I skip the seat selection process
    And I proceed by clicking the next button
    And I proceed to the insurance step

    # --- Insurance ---
    And I select "No insurance" option
    And I confirm the insurance selection

    # --- Payment Process ---
    And I choose "Credit Card" as the payment method
    And I fill in the card details:
      | cardNumber       | cardHolder  | expiry | cvc |
      | 4242424242424242 | Ahmet Demir | 12/28  | 123 |
    And I click "DONE" to confirm card details
    And I accept the payment terms and conditions
    And I click the "PAY" button

    # --- Verification ---
    Then I should see the "Payment failed" error message
    And the error description should be displayed