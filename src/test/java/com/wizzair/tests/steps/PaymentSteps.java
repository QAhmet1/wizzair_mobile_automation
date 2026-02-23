package com.wizzair.tests.steps;

import com.wizzair.framework.pages.PaymentPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

/**
 * Step definitions for Payment Inside a WebView scenario
 */
public class PaymentSteps {

    PaymentPage paymentPage = new PaymentPage();

    @And("I choose {string} as the payment method")
    public void i_choose_payment_method(String method) {
        paymentPage.selectCreditCard();
    }

    @And("I fill in the card details:")
    public void i_fill_card_details(DataTable dataTable) {
        // Steps 18-21: Multi-field entry
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        paymentPage.enterPaymentDetails(
                data.get(0).get("cardNumber"),
                data.get(0).get("cardHolder"),
                data.get(0).get("expiry"),
                data.get(0).get("cvc")
        );
    }

    @And("I click {string} to confirm card details")
    public void i_click_done_card(String btnName) {
        paymentPage.clickCardDone();
    }

    @And("I accept the payment terms and conditions")
    public void i_accept_terms() {
        paymentPage.tickTermsCheckbox();
    }

    @And("I click the {string} button")
    public void i_click_final_pay(String btnName) {
        paymentPage.clickPayButton();
    }

    @Then("I should see the {string} error message")
    public void i_should_see_error(String expectedError) {
        paymentPage.verifyPaymentFailedText(expectedError);
    }

    @And("the error description should be displayed")
    public void verify_error_desc() {
        paymentPage.verifyErrorDescriptionIsVisible();
    }

}

