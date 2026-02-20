package com.wizzair.framework.utils;

import com.wizzair.framework.config.AppConfig;
import com.wizzair.framework.drivers.DriverManager;
import com.wizzair.framework.enums.Platform;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;

import java.util.HashMap;
import java.util.Map;

/**
 * Utility class for handling scroll operations
 * Supports infinite scroll scenarios and platform-specific scrolling
 */
public class ScrollHelper {
    
    /**
     * Scroll down on the screen
     * @param scrollPercentage Percentage of screen height to scroll (0.0 to 1.0)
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
     * Scroll up on the screen
     * @param scrollPercentage Percentage of screen height to scroll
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
     * Perform scroll gesture from start to end coordinates
     * @param startX Start X coordinate
     * @param startY Start Y coordinate
     * @param endX End X coordinate
     * @param endY End Y coordinate
     */
    public static void scroll(int startX, int startY, int endX, int endY) {
        AppiumDriver driver = DriverManager.getDriver();
        Platform platform = AppConfig.getPlatform();
        
        if (platform == Platform.ANDROID) {
            // Android scroll using UiAutomator2
            Map<String, Object> params = new HashMap<>();
            params.put("startX", startX);
            params.put("startY", startY);
            params.put("endX", endX);
            params.put("endY", endY);
            params.put("duration", 1000);
            driver.executeScript("mobile: swipe", params);
        } else {
            // iOS scroll using XCUITest
            Map<String, Object> params = new HashMap<>();
            params.put("direction", "down");
            params.put("element", null);
            driver.executeScript("mobile: scroll", params);
        }
    }
    
    /**
     * Scroll until element is visible
     * Useful for infinite scroll scenarios
     * @param element Element to scroll to
     * @param maxScrolls Maximum number of scroll attempts
     * @return true if element becomes visible
     */
    public static boolean scrollToElement(WebElement element, int maxScrolls) {
        for (int i = 0; i < maxScrolls; i++) {
            try {
                if (element.isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // Element not visible yet
            }
            scrollDown(0.5); // Scroll half screen
            try {
                Thread.sleep(1000); // Wait for content to load
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        return false;
    }
    
    /**
     * Scroll within a specific element (e.g., list view)
     * @param element Container element to scroll within
     * @param direction "up" or "down"
     */
    public static void scrollInElement(WebElement element, String direction) {
        AppiumDriver driver = DriverManager.getDriver();
        Platform platform = AppConfig.getPlatform();
        
        Map<String, Object> params = new HashMap<>();
        params.put("direction", direction);
        params.put("element", element);
        
        if (platform == Platform.ANDROID) {
            driver.executeScript("mobile: swipeGesture", params);
        } else {
            driver.executeScript("mobile: scroll", params);
        }
    }
    
    /**
     * Perform infinite scroll until condition is met or max scrolls reached
     * @param condition Function that returns true when scroll should stop
     * @param maxScrolls Maximum number of scroll attempts
     * @return true if condition was met
     */
    public static boolean infiniteScrollUntil(java.util.function.Supplier<Boolean> condition, int maxScrolls) {
        for (int i = 0; i < maxScrolls; i++) {
            if (condition.get()) {
                return true;
            }
            scrollDown(0.5);
            try {
                Thread.sleep(1500); // Wait for new content to load
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        return false;
    }
}

