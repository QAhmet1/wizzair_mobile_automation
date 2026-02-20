package com.wizzair.tests.steps;

import com.wizzair.framework.pages.FlightSearchPage;
import com.wizzair.framework.pages.HomePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Step definitions for Flight Search with Infinite Scroll scenario
 */
public class FlightSearchSteps {

    private HomePage homePage;
    private FlightSearchPage flightSearchPage;

    @Given("I am on the Wizz Air home page")
    public void iAmOnTheWizzAirHomePage() {
        homePage = new HomePage();
        Assert.assertTrue(homePage.isPageLoaded(), "Home page should be loaded");
    }

    @When("I search for flights from {string} to {string}")
    public void iSearchForFlightsFromTo(String origin, String destination) {
        homePage.searchFlights(origin, destination);
        flightSearchPage = new FlightSearchPage();
    }

    @And("I wait for search results to load")
    public void iWaitForSearchResultsToLoad() {
        Assert.assertTrue(flightSearchPage.isPageLoaded(), 
            "Flight search results page should be loaded");
        flightSearchPage.waitForLoadingToComplete();
    }

    @And("I scroll down to load more flights {int} times")
    public void iScrollDownToLoadMoreFlightsTimes(int scrollCount) {
        flightSearchPage.scrollToLoadMoreFlights(scrollCount);
    }

    @Then("I should see flight {string} in the results")
    public void iShouldSeeFlightInTheResults(String flightNumber) {
        boolean found = flightSearchPage.findAndSelectFlight(flightNumber, 10);
        Assert.assertTrue(found, 
            "Flight " + flightNumber + " should be found in search results");
    }

    @Then("I should see at least {int} flights in the results")
    public void iShouldSeeAtLeastFlightsInTheResults(int minFlightCount) {
        int visibleCount = flightSearchPage.getVisibleFlightCount();
        Assert.assertTrue(visibleCount >= minFlightCount,
            "Should see at least " + minFlightCount + " flights, but found " + visibleCount);
    }

    @When("I select flight {string} from the search results")
    public void iSelectFlightFromTheSearchResults(String flightNumber) {
        boolean selected = flightSearchPage.findAndSelectFlight(flightNumber, 15);
        Assert.assertTrue(selected, 
            "Flight " + flightNumber + " should be selectable");
    }
}

