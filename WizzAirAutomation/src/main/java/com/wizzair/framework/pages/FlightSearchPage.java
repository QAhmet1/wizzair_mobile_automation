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

    // Flight list container
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/flightList")
    @iOSXCUITFindBy(accessibility = "Flight List")
    private WebElement flightList;

    // Individual flight items
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/flightItem")
    @iOSXCUITFindBy(accessibility = "Flight Item")
    private List<WebElement> flightItems;

    // Loading indicator
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/loadingIndicator")
    @iOSXCUITFindBy(accessibility = "Loading")
    private WebElement loadingIndicator;

    /**
     * Check if search results page is loaded
     * @return true if flight list is visible
     */
    public boolean isPageLoaded() {
        try {
            return isDisplayed(flightList);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Scroll down to load more flights (infinite scroll)
     * @param scrollCount Number of times to scroll
     */
    public void scrollToLoadMoreFlights(int scrollCount) {
        for (int i = 0; i < scrollCount; i++) {
            ScrollHelper.scrollDown(0.5);
            // Wait for content to load
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Find and select a specific flight by flight number
     * Uses infinite scroll to find the flight if not immediately visible
     * @param flightNumber Flight number to find (e.g., "W61234")
     * @param maxScrolls Maximum number of scroll attempts
     * @return true if flight was found and selected
     */
    public boolean findAndSelectFlight(String flightNumber, int maxScrolls) {
        // Try to find flight in current view
        for (WebElement flightItem : flightItems) {
            try {
                String flightText = getText(flightItem);
                if (flightText.contains(flightNumber)) {
                    click(flightItem);
                    return true;
                }
            } catch (Exception e) {
                // Continue searching
            }
        }

        // If not found, scroll and search
        for (int i = 0; i < maxScrolls; i++) {
            ScrollHelper.scrollDown(0.5);
            
            // Wait for new content to load
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }

            // Refresh flight items list - re-find elements
            try {
                // Re-initialize page factory to refresh elements
                PageFactory.initElements(new AppiumFieldDecorator(
                    driver, Duration.ofSeconds(com.wizzair.framework.config.AppConfig.getImplicitWait())), this);
            } catch (Exception e) {
                // Continue scrolling
            }

            // Check again
            for (WebElement flightItem : flightItems) {
                try {
                    String flightText = getText(flightItem);
                    if (flightText.contains(flightNumber)) {
                        click(flightItem);
                        return true;
                    }
                } catch (Exception e) {
                    // Continue searching
                }
            }
        }

        return false;
    }

    /**
     * Get count of currently visible flights
     * @return Number of flight items visible
     */
    public int getVisibleFlightCount() {
        try {
            return flightItems.size();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Wait for loading to complete
     */
    public void waitForLoadingToComplete() {
        try {
            WaitStrategy.waitForElementInvisible(loadingIndicator, 30);
        } catch (Exception e) {
            // Loading indicator may not be present, continue
        }
    }
}

