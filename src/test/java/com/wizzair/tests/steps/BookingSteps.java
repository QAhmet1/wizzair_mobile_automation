package com.wizzair.tests.steps;

import com.wizzair.framework.pages.BookingPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import io.cucumber.datatable.DataTable;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class BookingSteps {

    // Instantiate Page Objects
    BookingPage bookingPage = new BookingPage();


    @When("I select the first available flight from the list")
    public void i_select_the_first_flight() {
        // Select first journey price
        bookingPage.searchFlight("London Luton","Budapest",15);
        bookingPage.clickFirstFlight();
    }
    @And("I handle the price change notification if it appears")
    public void iHandleThePriceChangeNotificationIfItAppears() {
        bookingPage.handlePriceChangeModal();
    }

    @And("I select the {string} fare option")
    public void i_select_fare_option(String fareType) {
        bookingPage.selectFirstFlightAndFare();
    }

    @And("I proceed by clicking the next button")
    public void i_proceed_by_clicking_next() {
        bookingPage.clickNextButton();
    }

    @And("I decline the Wizz Discount Club offer")
    public void i_decline_wdc() {
        bookingPage.clickTnCBox();
        bookingPage.scrollAndClickWdcNo();

    }

    @And("I select {string} for special assistance")
    public void i_select_prm_option(String option) {
        bookingPage.clickPrmNo();
    }

    @And("I select a small checked-in bag")
    public void i_select_small_bag() {
        bookingPage.selectSmallBag();
    }

    @And("I confirm cabin baggage selection")
    public void i_confirm_cabin_bag() {
        bookingPage.confirmCabinBag();
    }

    @And("I skip the seat selection process")
    public void i_skip_seats() {
        bookingPage.skipSeatSelection();
    }

    @And("I proceed to the insurance step")
    public void i_proceed_to_insurance() {
        bookingPage.clickNextButton();
    }

    @And("I select {string} option")
    public void i_select_insurance_option(String option) {
        bookingPage.selectInsuranceOption(option);
    }

    @And("I confirm the insurance selection")
    public void i_confirm_insurance() {
        bookingPage.clickInsuranceDone();
    }
}