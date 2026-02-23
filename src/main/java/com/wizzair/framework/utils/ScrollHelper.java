package com.wizzair.framework.utils;

import com.wizzair.framework.config.AppConfig;
import com.wizzair.framework.drivers.DriverManager;
import com.wizzair.framework.enums.Platform;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Utility class for handling scroll operations.
 * Supports infinite scroll scenarios and platform-specific scrolling.
 */
public class ScrollHelper {

    /**
     * Performs a vertical swipe based on screen ratios.
     * Use this as a fallback when element-specific dragging fails.
     */
    public static void scrollByScreenRatio() {
        AppiumDriver driver = DriverManager.getDriver();
        Dimension screenDimensions = driver.manage().window().getSize();

        int x = screenDimensions.width / 2;
        int startY = (int) (screenDimensions.height * 0.8);
        int endY = (int) (screenDimensions.height * 0.3);

        performGesture(x, startY, x, endY, 1000);
    }

    /**
     * Internal method to execute the W3C touch gesture.
     */
    private static void performGesture(int startX, int startY, int endX, int endY, int durationMs) {
        AppiumDriver driver = DriverManager.getDriver();
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence gesture = new Sequence(finger, 1);

        gesture.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        gesture.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        gesture.addAction(finger.createPointerMove(Duration.ofMillis(durationMs), PointerInput.Origin.viewport(), endX, endY));
        gesture.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(gesture));
    }

    /**
     * Continuous scrolling until the target element is visible in the viewport.
     * @param targetElement The element to look for.
     */
    public static void dragElementUpUntilVisible(WebElement targetElement) {
        int maxAttempts = 10;
        for (int i = 0; i < maxAttempts; i++) {
            try {
                if (targetElement.isDisplayed()) {
                    return;
                }
            } catch (Exception ignored) {
                // Element not found yet
            }
            scrollByScreenRatio();

            try { Thread.sleep(500); } catch (InterruptedException ignored) {}
        }
        throw new RuntimeException("Target element did not become visible after dragging.");
    }

    /**
     * Standard scroll down by percentage using the platform-specific commands.
     */
    public static void scrollDown(double scrollPercentage) {
        AppiumDriver driver = DriverManager.getDriver();
        Dimension size = driver.manage().window().getSize();
        int startY = (int) (size.height * (1 - scrollPercentage));
        int endY = (int) (size.height * scrollPercentage);
        int centerX = size.width / 2;

        scroll(centerX, startY, centerX, endY);
    }

    /**
     * Standard scroll up by percentage.
     */
    public static void scrollUp(double scrollPercentage) {
        AppiumDriver driver = DriverManager.getDriver();
        Dimension size = driver.manage().window().getSize();
        int startY = (int) (size.height * scrollPercentage);
        int endY = (int) (size.height * (1 - scrollPercentage));
        int centerX = size.width / 2;

        scroll(centerX, startY, centerX, endY);
    }

    /**
     * Executes native scroll/swipe scripts based on the platform.
     */
    public static void scroll(int startX, int startY, int endX, int endY) {
        AppiumDriver driver = DriverManager.getDriver();
        Platform platform = AppConfig.getPlatform();

        if (platform == Platform.ANDROID) {
            Map<String, Object> params = new HashMap<>();
            params.put("startX", startX);
            params.put("startY", startY);
            params.put("endX", endX);
            params.put("endY", endY);
            params.put("duration", 1000);
            driver.executeScript("mobile: swipe", params);
        } else {
            Map<String, Object> params = new HashMap<>();
            params.put("direction", "down");
            params.put("element", null);
            driver.executeScript("mobile: scroll", params);
        }
    }

    /**
     * Native scroll to a specific text.
     * This is highly optimized for performance, especially on Android.
     * @param text The exact text of the element to scroll to.
     */
    public static void scrollToText(String text) {
        AppiumDriver driver = DriverManager.getDriver();
        Platform platform = AppConfig.getPlatform();

        if (platform == Platform.ANDROID) {
            // Native Android scroll - extremely fast performance
            ((AndroidDriver) driver).findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true))" +
                            ".scrollIntoView(new UiSelector().text(\"" + text + "\"))")).click();
        } else if (platform == Platform.IOS) {
            // Native iOS scroll using predicate string
            Map<String, Object> params = new HashMap<>();
            params.put("predicateString", "label == '" + text + "'");
            params.put("direction", "down");
            driver.executeScript("mobile: scroll", params);
        }
    }
}