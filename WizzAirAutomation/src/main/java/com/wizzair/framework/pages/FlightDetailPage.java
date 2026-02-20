package com.wizzair.framework.pages;

import com.wizzair.framework.utils.PermissionHandler;
import com.wizzair.framework.utils.WaitStrategy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for Flight Detail screen
 * Displays flight information after deep link or search
 */
public class FlightDetailPage extends BasePage {

    // Flight number display
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/flightNumber")
    @iOSXCUITFindBy(accessibility = "Flight Number")
    private WebElement flightNumber;

    // Departure city/airport
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/departureCity")
    @iOSXCUITFindBy(accessibility = "Departure City")
    private WebElement departureCity;

    // Arrival city/airport
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/arrivalCity")
    @iOSXCUITFindBy(accessibility = "Arrival City")
    private WebElement arrivalCity;

    // Flight date/time info
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/flightDate")
    @iOSXCUITFindBy(accessibility = "Flight Date")
    private WebElement flightDateInfo;

    // Price elements
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/price")
    @iOSXCUITFindBy(accessibility = "Price")
    private List<WebElement> prices;

    // Basic bundle option
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/basicBundle")
    @iOSXCUITFindBy(accessibility = "BASIC")
    private WebElement basicBundleOption;

    // Select/Continue button
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/selectButton")
    @iOSXCUITFindBy(accessibility = "Select")
    private WebElement selectButton;

    /**
     * Handle all system permission popups that may appear
     */
    public void handlePermissions() {
        PermissionHandler.handleAllPermissions();
    }

    /**
     * Verify if flight detail page is loaded
     * @return true if page is loaded
     */
    public boolean isPageLoaded() {
        try {
            return isDisplayed(departureCity) && isDisplayed(arrivalCity);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get flight number text
     * @return Flight number string
     */
    public String getFlightNumberText() {
        try {
            return getText(flightNumber);
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Get departure city text
     * @return Departure city name
     */
    public String getDepartureCity() {
        return getText(departureCity);
    }

    /**
     * Get arrival city text
     * @return Arrival city name
     */
    public String getArrivalCity() {
        return getText(arrivalCity);
    }

    /**
     * Get flight date/time info
     * @return Date/time string
     */
    public String getFlightDateTime() {
        try {
            return getText(flightDateInfo);
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Verify flight details match expected values
     * @param expectedFlightNumber Expected flight number (can be partial)
     * @return true if flight number contains expected value
     */
    public boolean verifyFlightDetails(String expectedFlightNumber) {
        String actualFlightNumber = getFlightNumberText();
        return actualFlightNumber.contains(expectedFlightNumber);
    }

    /**
     * Click on basic bundle option
     */
    public void selectBasicBundle() {
        click(basicBundleOption);
    }

    /**
     * Click select/continue button
     */
    public void clickSelect() {
        click(selectButton);
    }
}