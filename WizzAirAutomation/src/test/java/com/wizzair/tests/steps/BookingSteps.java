package com.wizzair.tests.steps;

import com.wizzair.framework.pages.BookingPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Step definitions for Price Change During Booking scenario
 */
public class BookingSteps {

    private BookingPage bookingPage;

    public BookingSteps() {
        bookingPage = new BookingPage();
    }

    @When("I proceed to the booking page")
    public void iProceedToTheBookingPage() {
        Assert.assertTrue(bookingPage.isPageLoaded(), 
            "Booking page should be loaded");
    }

    @When("a price change modal appears")
    public void aPriceChangeModalAppears() {
        // Price change modal may appear automatically during booking flow
        // This step documents the expected behavior
    }

    @Then("I should see the price change modal")
    public void iShouldSeeThePriceChangeModal() {
        Assert.assertTrue(bookingPage.isPriceChangeModalDisplayed(),
            "Price change modal should be displayed");
    }

    @When("I accept the price change")
    public void iAcceptThePriceChange() {
        bookingPage.handlePriceChangeModal();
    }

    @Then("the booking flow should continue")
    public void theBookingFlowShouldContinue() {
        // Verify that we can still interact with booking page after handling modal
        Assert.assertTrue(bookingPage.isPageLoaded(),
            "Booking page should still be accessible after handling price change");
    }

    @When("I enter passenger details:")
    public void iEnterPassengerDetails(io.cucumber.datatable.DataTable dataTable) {
        var details = dataTable.asMap(String.class, String.class);
        bookingPage.fillPassengerDetails(
            details.get("firstName"),
            details.get("lastName"),
            details.get("email"),
            details.get("phone")
        );
    }

    @And("I enter first name {string}, last name {string}, email {string}, and phone {string}")
    public void iEnterPassengerDetails(String firstName, String lastName, String email, String phone) {
        bookingPage.fillPassengerDetails(firstName, lastName, email, phone);
    }

    @Then("I should see the entered passenger details preserved")
    public void iShouldSeeTheEnteredPassengerDetailsPreserved(io.cucumber.datatable.DataTable dataTable) {
        var details = dataTable.asMap(String.class, String.class);
        boolean preserved = bookingPage.verifyPassengerDetailsPreserved(
            details.get("firstName"),
            details.get("lastName"),
            details.get("email")
        );
        Assert.assertTrue(preserved,
            "Passenger details should be preserved after app resume");
    }

    @And("I continue to payment")
    public void iContinueToPayment() {
        bookingPage.continueToPayment();
    }
}

