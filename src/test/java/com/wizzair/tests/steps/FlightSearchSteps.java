package com.wizzair.tests.steps;

import com.wizzair.framework.pages.FlightSearchPage;
import com.wizzair.framework.pages.HomePage;
import com.wizzair.framework.utils.ScrollHelper;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Step definitions for Flight Search with Infinite Scroll scenario
 */
public class FlightSearchSteps {
    // Initialize the page object
    FlightSearchPage flightSearchPage = new FlightSearchPage();

    @Given("I am on the Home Page")
    public void iAmOnTheHomePage() {
        // Here you can add logic to verify if the app is opened or handle initial pop-ups
        System.out.println("Starting the test: User is on Home Page.");
    }

    @When("I search for flights from {string} in Fare Finder")
    public void iSearchForFlightsFromInFareFinder(String departureCity) {
        /*
         * Navigates to Fare Finder tab and selects the departure city.
         * Uses @AndroidFindBy and @iOSXCUITFindBy internally.
         */
        flightSearchPage.searchFareFinder(departureCity);
    }

    @And("I scroll down the results to find {string}")
    public void iScrollDownTheResultsToFind(String targetCity) {
        /*
         * Executes the infinite scroll logic until the target city element is found.
         * Uses the cross-platform swipeUp() method from BasePage.
         */
        ScrollHelper.scrollToText(targetCity);
    }

    @Then("I should verify that {string} is visible on the list")
    public void iShouldVerifyThatIsVisibleOnTheList(String expectedCity) {
        /*
         * The verification is handled during the scroll loop via isDisplayed().
         * If the loop finishes without finding the city, it throws a RuntimeException.
         */
        Assert.assertTrue(flightSearchPage.getElementByText(expectedCity).isDisplayed(),
                "ERROR: The city [" + expectedCity + "] was not visible on the list after scrolling!");

        System.out.println("LOG: Successfully verified that " + expectedCity + " is visible.");
    }
}