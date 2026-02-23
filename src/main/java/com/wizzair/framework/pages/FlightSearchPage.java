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

        // Locate the city from the list dynamically
        getElementByText(departureCity);
    }
}