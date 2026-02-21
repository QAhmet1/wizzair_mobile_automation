package com.wizzair.tests.steps;

import com.wizzair.framework.pages.FlightDetailPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class DeepLinkSteps {

    // Sayfa nesnesini burada tanımlayıp her adımda kullanabiliriz
    private FlightDetailPage flightDetailPage = new FlightDetailPage();

    @Given("I launch the Wizz Air app via deep link {string}")
    public void iLaunchTheWizzAirAppViaDeepLink(String deepLinkUrl) {
        flightDetailPage.openDeepLink(deepLinkUrl);
    }

    @Given("I launch the app with flight deep link from {string} to {string} on {string}")
    public void iLaunchTheAppWithFlightDeepLink(String departure, String arrival, String date) {
        flightDetailPage.openFlightDeepLink(departure, arrival, date);
    }

    @And("I handle all system permission popups")
    public void iHandleAllSystemPermissionPopups() {
        flightDetailPage.handlePermissions();
    }

    @Then("I should see the flight details screen for {string}")
    public void iShouldSeeTheFlightDetailsScreenFor(String expectedFlightTitle) {
        Assert.assertTrue(flightDetailPage.isPageLoaded(), "Page NOT loaded!");
        // Daha önce yazdığın verifyFlightDetails artık toolbarTitle'ı kontrol ediyor
        Assert.assertTrue(flightDetailPage.verifyFlightDetails(expectedFlightTitle),
                "Title mismatch! Expected: " + expectedFlightTitle);
    }

    @Then("I should see departure city {string} and arrival city {string}")
    public void iShouldSeeDepartureCityAndArrivalCity(String expectedDep, String expectedArr) {
        // FlightDetailPage içindeki split/parçalama mantığını kullanır
        String actualDep = flightDetailPage.getDepartureCity();
        String actualArr = flightDetailPage.getArrivalCity();

        Assert.assertEquals(actualDep, expectedDep, "Departure mismatch!");
        Assert.assertEquals(actualArr, expectedArr, "Arrival mismatch!");
    }
}