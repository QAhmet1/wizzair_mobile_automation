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

    private BookingPage bookingPage;
    private String savedFirstName;
    private String savedLastName;
    private String savedEmail;

    @When("I am entering passenger details")
    public void iAmEnteringPassengerDetails() {
        bookingPage = new BookingPage();
        Assert.assertTrue(bookingPage.isPageLoaded(),
            "Booking page should be loaded for entering passenger details");
    }

    @And("I enter first name {string}, last name {string}, and email {string}")
    public void iEnterPassengerDetails(String firstName, String lastName, String email) {
        bookingPage.fillPassengerDetails(firstName, lastName, email, "1234567890");
        
        // Save values for verification after resume
        savedFirstName = firstName;
        savedLastName = lastName;
        savedEmail = email;
    }

    @When("I send the app to background for {int} seconds")
    public void iSendTheAppToBackgroundForSeconds(int seconds) {
        AppStateManager.sendAppToBackground(seconds);
    }

    @When("I send the app to background")
    public void iSendTheAppToBackground() {
        AppStateManager.sendAppToBackground();
    }

    @And("I resume the app")
    public void iResumeTheApp() {
        AppStateManager.activateApp();
        
        // Wait for app to resume and page to reload
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Reinitialize page object after resume
        bookingPage = new BookingPage();
    }

    @Then("I should see that the previously entered data is preserved")
    public void iShouldSeeThatThePreviouslyEnteredDataIsPreserved() {
        Assert.assertTrue(bookingPage.isPageLoaded(),
            "Booking page should be loaded after resume");
        
        boolean preserved = bookingPage.verifyPassengerDetailsPreserved(
            savedFirstName, savedLastName, savedEmail);
        
        Assert.assertTrue(preserved,
            "Previously entered passenger details should be preserved after app resume");
    }

    @Then("the passenger details form should still contain the entered values")
    public void thePassengerDetailsFormShouldStillContainTheEnteredValues() {
        String actualFirstName = bookingPage.getFirstName();
        String actualLastName = bookingPage.getLastName();
        String actualEmail = bookingPage.getEmail();
        
        Assert.assertEquals(actualFirstName, savedFirstName,
            "First name should be preserved");
        Assert.assertEquals(actualLastName, savedLastName,
            "Last name should be preserved");
        Assert.assertEquals(actualEmail, savedEmail,
            "Email should be preserved");
    }
}

