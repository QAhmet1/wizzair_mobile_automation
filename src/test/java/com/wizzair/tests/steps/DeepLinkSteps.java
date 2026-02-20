package com.wizzair.tests.steps;

import com.wizzair.framework.pages.FlightDetailPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;

/**
 * Step definitions for Deep Link + First Launch + Permissions scenario
 */
public class DeepLinkSteps {

    private FlightDetailPage flightDetailPage;

    @Given("I launch the Wizz Air app via deep link {string}")
    public void iLaunchTheWizzAirAppViaDeepLink(String deepLinkUrl) {
        flightDetailPage = new FlightDetailPage();
        flightDetailPage.openDeepLink(deepLinkUrl);
    }

    @Given("I launch the app with flight deep link for flight {string}")
    public void iLaunchTheAppWithFlightDeepLinkForFlight(String flightNumber) {
        flightDetailPage = new FlightDetailPage();
        flightDetailPage.openFlightDeepLinkByNumber(flightNumber);
    }

    @Given("I launch the app with flight deep link from {string} to {string} on {string}")
    public void iLaunchTheAppWithFlightDeepLink(String departure, String arrival, String date) {
        flightDetailPage = new FlightDetailPage();
        flightDetailPage.openFlightDeepLink(departure, arrival, date);
    }

    @And("I handle all system permission popups")
    public void iHandleAllSystemPermissionPopups() {
        flightDetailPage.handlePermissions();
    }

    @Then("I should see the flight details screen for {string}")
    public void iShouldSeeTheFlightDetailsScreenFor(String expectedFlightNumber) {
        Assert.assertTrue(flightDetailPage.isPageLoaded(), 
            "Flight detail page should be loaded");
        Assert.assertTrue(flightDetailPage.verifyFlightDetails(expectedFlightNumber),
            "Flight details should match expected flight number: " + expectedFlightNumber);
    }

    @Then("I should see departure city {string} and arrival city {string}")
    public void iShouldSeeDepartureCityAndArrivalCity(String expectedDeparture, String expectedArrival) {
        String actualDeparture = flightDetailPage.getDepartureCity();
        String actualArrival = flightDetailPage.getArrivalCity();
        
        Assert.assertTrue(actualDeparture.contains(expectedDeparture),
            "Departure city should contain: " + expectedDeparture);
        Assert.assertTrue(actualArrival.contains(expectedArrival),
            "Arrival city should contain: " + expectedArrival);
    }
}

