package com.wizzair.framework.pages;

import com.wizzair.framework.config.AppConfig;
import com.wizzair.framework.drivers.DriverManager;
import com.wizzair.framework.enums.Platform;
import com.wizzair.framework.utils.WaitStrategy;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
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

    /**
     * Generic vertical swipe that works for both Android and iOS.
     * Includes English comments as requested.
     */
    public void swipeUp() {
        String platform = AppConfig.getPlatform().getValue(); // Getting platform from your config

        if (platform.equalsIgnoreCase("Android")) {
            // Standard W3C Action for Android
            int width = driver.manage().window().getSize().width;
            int height = driver.manage().window().getSize().height;
            int startX = width / 2;
            int startY = (int) (height * 0.7);
            int endY = (int) (height * 0.3);

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), startX, endY));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(Collections.singletonList(swipe));
        } else {
            // iOS specific optimized swipe
            Map<String, Object> params = new HashMap<>();
            params.put("direction", "up");
            driver.executeScript("mobile: swipe", params);
        }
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

    public void scrollToElement(String text) {
        // Android native scrolling is much faster than manual swipe sequences
        Platform platform = AppConfig.getPlatform();

        if (platform == Platform.ANDROID) {
            // Android native scroll - the one that brought us down to 51s!
            ((AndroidDriver) DriverManager.getDriver()).findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true))" +
                            ".scrollIntoView(new UiSelector().text(\"" + text + "\"))"));
        } else if (platform == Platform.IOS) {
            // iOS native scroll (XCUITest)
            Map<String, Object> params = new HashMap<>();
            params.put("predicateString", "label == '" + text + "'");
            params.put("direction", "down");
            DriverManager.getDriver().executeScript("mobile: scroll", params);
        }
    }
}