package com.wizzair.framework.pages;

import com.wizzair.framework.utils.ScrollHelper;
import com.wizzair.framework.utils.WaitStrategy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;
import java.util.List;

/**
 * Page Object for Flight Search Results page
 * Handles infinite scroll and flight selection
 */
public class FlightSearchPage extends BasePage {

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Fare finder\")")
    @iOSXCUITFindBy(accessibility = "Fare finder")
    private WebElement fareFinderTab;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"LEAVING FROM\")")
    @iOSXCUITFindBy(accessibility = "LEAVING FROM")
    private WebElement leavingFromField;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Search flights\")")
    @iOSXCUITFindBy(accessibility = "Search flights")
    private WebElement searchFlightsButton;

    /**
     * Navigates to Fare Finder and starts search.
     * @param departureCity "Tirana"
     */
    public void searchFareFinder(String departureCity) {
        fareFinderTab.click();
        leavingFromField.click();

        // Select departure city from the list dynamically
        getElementByText(departureCity).click();

        searchFlightsButton.click();
    }

    /**
     * Performs infinite scroll until the destination city is found and verified.
     * @param targetCity "Larnaca"
     */
    public void scrollUntilDestinationFound(String targetCity) {
        boolean isFound = false;
        int maxScrolls = 20;

        for (int i = 0; i < maxScrolls; i++) {
            try {
                WebElement cityElement = getElementByText(targetCity);
                if (cityElement.isDisplayed()) {
                    System.out.println("Verified: " + targetCity + " is visible.");
                    // Optional: cityElement.click(); // If you want to select it
                    isFound = true;
                    break;
                }
            } catch (Exception e) {
                swipeUp(); // Performs platform-specific swipe
            }
        }

        if (!isFound) {
            throw new RuntimeException("Target city " + targetCity + " not found after scrolling.");
        }
    }
}