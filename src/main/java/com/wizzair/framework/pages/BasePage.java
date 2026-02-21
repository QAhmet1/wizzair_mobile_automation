package com.wizzair.framework.pages;

import com.wizzair.framework.config.AppConfig;
import com.wizzair.framework.drivers.DriverManager;
import com.wizzair.framework.utils.WaitStrategy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * Base page class providing common functionality for all page objects
 * Implements Page Object Model pattern with platform-agnostic methods
 */
public class BasePage {
    protected AppiumDriver driver;
    protected WebDriverWait wait;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        if (this.driver == null) {
            throw new RuntimeException("Driver is null! Ensure Hooks.setUp() is running correctly.");
        }
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(AppConfig.getImplicitWait())), this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(AppConfig.getDefaultTimeout()));
    }

    /**
     * Click element with explicit wait for visibility and clickability
     * @param element WebElement to click
     */
    protected void click(WebElement element) {
        WaitStrategy.waitForElementClickable(element, null).click();
    }

    /**
     * Send text to element with explicit wait
     * @param element WebElement to send text to
     * @param text Text to send
     */
    protected void sendKeys(WebElement element, String text) {
        WaitStrategy.waitForElementVisible(element, null);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Get text from element with explicit wait
     * @param element WebElement to get text from
     * @return Text content
     */
    protected String getText(WebElement element) {
        return WaitStrategy.waitForElementVisible(element, null).getText();
    }

    /**
     * Check if element is displayed
     * @param element WebElement to check
     * @return true if element is displayed
     */
    protected boolean isDisplayed(WebElement element) {
        try {
            return WaitStrategy.waitForElementVisible(element, AppConfig.getLongTimeout()) != null;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Open deep link URL
     * Supports both Android and iOS deep linking
     * @param url Deep link URL
     */
    public void openDeepLink(String url) {
        Map<String, Object> params = new HashMap<>();
        params.put("url", url);

        // Get app package/bundle ID from configuration
        String appPackage = AppConfig.getAndroidAppPackage();
        String bundleId = AppConfig.getIosBundleId();

        if (appPackage != null && !appPackage.isEmpty()) {
            params.put("package", appPackage);
        } else if (bundleId != null && !bundleId.isEmpty()) {
            params.put("bundleId", bundleId);
        }

        try {
            driver.executeScript("mobile: deepLink", params);
        } catch (Exception e) {
            // Fallback: Try using Android shell command for Android
            if (appPackage != null && !appPackage.isEmpty()) {
                try {
                    Map<String, Object> shellParams = new HashMap<>();
                    shellParams.put("command", "am");
                    shellParams.put("args", java.util.Arrays.asList(
                        "start",
                        "-a", "android.intent.action.VIEW",
                        "-d", url,
                        appPackage
                    ));
                    driver.executeScript("mobile: shell", shellParams);
                } catch (Exception ex) {
                    // Last fallback
                    driver.get(url);
                }
            } else {
                driver.get(url);
            }
        }
    }

    /**
     * Open flight deep link with specific parameters
     * @param departure Departure airport code (e.g., LTN)
     * @param arrival Arrival airport code (e.g., BUD)
     * @param date Flight date in YYYY-MM-DD format
     */
    public void openFlightDeepLink(String departure, String arrival, String date) {
        /*
         * Using custom scheme 'wizzair://' instead of 'https://'
         * to ensure Android Intent resolver picks the app directly.
         */
        String deepLink = String.format("wizzair://booking/select-flight/%s/%s/%s/null/1/0/0/null",
                departure, arrival, date);
        openDeepLink(deepLink);
    }

    /**
     * Open flight deep link by flight number
     * @param flightNumber Flight number (e.g., W61234)
     */
    public void openFlightDeepLinkByNumber(String flightNumber) {
        String baseUrl = AppConfig.getDeepLinkBaseUrl();
        String url = String.format("%s/en-gb/flights/%s", baseUrl, flightNumber);
        openDeepLink(url);
    }
}