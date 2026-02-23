package com.wizzair.tests.steps;

import com.wizzair.framework.config.AppConfig;
import com.wizzair.framework.pages.BookingPage;
import com.wizzair.framework.utils.AppStateManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Step definitions for App Background and Resume scenario
 */
public class AppStateSteps {

   BookingPage bookingPage = new BookingPage();


    @And("I navigate to Find Booking section")
    public void i_navigate_to_find_booking() {
        bookingPage.goToFindBooking();
    }

    @And("I enter {string} as passenger last name")
    public void i_enter_last_name(String lastName) {
        bookingPage.enterLastName(lastName);
    }

    @And("I send the app to background for {int} seconds")
    public void i_send_app_to_background(int seconds) {
        // Standard Appium command for both platforms
        bookingPage.sendAppToBackground(seconds);
    }

    @Then("the last name field should still contain {string}")
    public void verify_last_name_preserved(String expectedValue) {
        String actualValue = bookingPage.getEnteredLastName();
        Assert.assertEquals(actualValue,expectedValue,"Data lost after background resume!");

    }

    @And("I click {string} button")
    public void iClickButton(String arg0) {
        bookingPage.clickFindBooking();
    }
}