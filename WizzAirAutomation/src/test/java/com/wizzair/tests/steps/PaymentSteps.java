package com.wizzair.tests.steps;

import com.wizzair.framework.pages.PaymentPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Step definitions for Payment Inside a WebView scenario
 */
public class PaymentSteps {

    private PaymentPage paymentPage;

    public PaymentSteps() {
        paymentPage = new PaymentPage();
    }

    @When("I proceed to the payment step")
    public void iProceedToThePaymentStep() {
        Assert.assertTrue(paymentPage.isPageLoaded(),
            "Payment page should be loaded");
    }

    @Then("I should see the payment form in a WebView")
    public void iShouldSeeThePaymentFormInAWebView() {
        boolean webViewAvailable = paymentPage.switchToWebViewContext();
        Assert.assertTrue(webViewAvailable,
            "WebView context should be available for payment form");
        
        // Switch back to native for other operations
        paymentPage.switchToNativeContext();
    }

    @When("I fill in the payment form with card number {string}, cardholder {string}, expiry {string}, and CVV {string}")
    public void iFillInThePaymentForm(String cardNumber, String cardholderName, String expiryDate, String cvv) {
        paymentPage.fillPaymentForm(cardNumber, cardholderName, expiryDate, cvv);
    }

    @And("I submit the payment")
    public void iSubmitThePayment() {
        // Payment submission is handled in fillPaymentForm method
        // This step is for clarity in the feature file
    }

    @Then("I should return to the native app context")
    public void iShouldReturnToTheNativeAppContext() {
        boolean inNativeContext = paymentPage.switchToNativeContext();
        Assert.assertTrue(inNativeContext,
            "Should be back in native app context after payment");
    }

    @And("I should see payment confirmation")
    public void iShouldSeePaymentConfirmation() {
        boolean paymentSuccess = paymentPage.verifyPaymentSuccess();
        Assert.assertTrue(paymentSuccess,
            "Payment should be successful");
    }

    @When("I complete the payment with card number {string}, cardholder {string}, expiry {string}, and CVV {string}")
    public void iCompleteThePayment(String cardNumber, String cardholderName, String expiryDate, String cvv) {
        boolean success = paymentPage.completePayment(cardNumber, cardholderName, expiryDate, cvv);
        Assert.assertTrue(success, "Payment should complete successfully");
    }
}

