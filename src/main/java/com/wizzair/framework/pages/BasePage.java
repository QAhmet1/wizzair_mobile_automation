package com.wizzair.framework.pages;

import com.wizzair.framework.config.AppConfig;
import com.wizzair.framework.drivers.DriverManager;
import com.wizzair.framework.enums.Platform;
import com.wizzair.framework.utils.AppStateManager;
import com.wizzair.framework.utils.WaitStrategy;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;
import java.time.Duration;
import java.util.Collections;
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
     * Enhanced click method with a retry mechanism to handle StaleElementReferenceException.
     * Especially useful for dynamic mobile views and bottom sheets.
     */
    protected void click(WebElement element) {
        int attempts = 0;
        while (attempts < 3) {
            try {
                // Re-finding and clicking the element in one go
                WaitStrategy.waitForElementClickable(element, 15).click();
                return; // Exit if successful
            } catch (StaleElementReferenceException e) {
                System.out.println("Stale element detected on attempt " + (attempts + 1) + ". Retrying...");
                // Small pause to let the UI stabilize
                try { Thread.sleep(500); } catch (InterruptedException ignored) {}
            } catch (Exception e) {
                // For other exceptions, throw immediately
                throw e;
            }
            attempts++;
        }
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
     * Finds an element dynamically based on text/label for cross-platform support.
     */
    public WebElement getElementByText(String text) {
        String platform = AppConfig.getPlatform().getValue();
        if (platform.equalsIgnoreCase("Android")) {
            return driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"" + text + "\")"));
        } else {
            return driver.findElement(AppiumBy.iOSNsPredicateString("label == '" + text + "' OR name == '" + text + "'"));
        }
    }

    /**
     * This method resides in your BasePage (or a Utility class).
     * It uses the 'InteractsWithApps' interface which is standard for AppiumDriver.
     */
    public void sendAppToBackground(int seconds) {
        // We cast the driver to InteractsWithApps to access mobile-specific app lifecycle methods
        AppStateManager.sendAppToBackground(seconds);
    }
}