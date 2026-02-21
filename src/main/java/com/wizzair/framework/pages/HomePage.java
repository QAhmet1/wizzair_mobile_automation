package com.wizzair.framework.pages;

import com.wizzair.framework.config.AppConfig;
import com.wizzair.framework.enums.Platform;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * Page Object for Home/Main screen of Wizz Air app
 */
public class HomePage extends BasePage {

    // Search button/link
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/home_search_searchButton")
    @iOSXCUITFindBy(accessibility = "Search Flights")
    private WebElement searchButton;

    // Origin airport input
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/home_search_leavingStation")
    @iOSXCUITFindBy(accessibility = "From")
    private WebElement originInput;

    // Destination airport input
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/home_search_arrivalStation")
    @iOSXCUITFindBy(accessibility = "To")
    private WebElement destinationInput;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/airport_list_searchbar")
    @iOSXCUITFindBy(accessibility = "search_airport")
    private WebElement searchInputField;

    // Search/Find flights button
    @AndroidFindBy(xpath= "//android.widget.TextView[@text=\"Find booking\"]")
    @iOSXCUITFindBy(accessibility = "Find Flights")
    private WebElement findFlightsButton;

    /**
     * Click on search button to start flight search
     */
    public void clickSearchButton() {
        click(searchButton);
    }

    /**
     * Enter origin airport code
     * @param originCode Airport code (e.g., "LTN")
     */
    public void enterOrigin(String originCode) {
        click(originInput);
        sendKeys(originInput, originCode);
    }

    /**
     * Enter destination airport code
     * @param destinationCode Airport code (e.g., "BUD")
     */
    public void enterDestination(String destinationCode) {
        click(destinationInput);
        sendKeys(destinationInput, destinationCode);
    }

    /**
     * Perform flight search with origin and destination
     * @param origin Origin airport code
     * @param destination Destination airport code
     */
    public void searchFlights(String origin, String destination) {
        enterOrigin(origin);
        enterDestination(destination);
        click(findFlightsButton);
    }

    /**
     * Check if home page is loaded
     * @return true if search button is visible
     */
    public boolean isPageLoaded() {
        return isDisplayed(searchButton);
    }
}

