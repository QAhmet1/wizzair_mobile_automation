package com.wizzair.framework.utils;

import com.wizzair.framework.config.AppConfig;
import com.wizzair.framework.drivers.DriverManager;
import com.wizzair.framework.enums.Platform;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;

/**
 * Utility class for handling system permission popups
 * Supports both Android and iOS permission dialogs
 */
public class PermissionHandler {
    
    private static final int PERMISSION_TIMEOUT = 5; // Short timeout for permission popups
    
    /**
     * Handle all system permission popups that may appear
     * Attempts to click "Allow" or "OK" buttons on permission dialogs
     */
    public static void handleAllPermissions() {
        Platform platform = AppConfig.getPlatform();
        
        if (platform == Platform.ANDROID) {
            handleAndroidPermissions();
        } else {
            handleIOSPermissions();
        }
    }
    
    /**
     * Handle Android permission popups
     * Common Android permission button texts: "Allow", "OK", "While using the app", etc.
     */
    private static void handleAndroidPermissions() {
        AppiumDriver driver = DriverManager.getDriver();

        // Combine all texts and resource IDs into a single XPath to minimize driver calls
        // This significantly reduces the time spent if popups are not present
        String combinedXpath = "//*[" +
                "contains(@text, 'Allow') or contains(@text, 'ALLOW') or " +
                "contains(@text, 'While using the app') or contains(@text, 'OK') or " +
                "contains(@text, 'Yes') or contains(@text, 'Accept') or " +
                "contains(@resource-id, 'permission_allow_button') or " +
                "contains(@resource-id, 'android:id/button1')]";

        // Set a very short timeout for this check only (1-2 seconds)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

        try {
            // Find all matching elements at once
            List<WebElement> permissionButtons = driver.findElements(By.xpath(combinedXpath));

            for (WebElement button : permissionButtons) {
                if (button.isDisplayed()) {
                    button.click();
                    // Brief pause for the next potential popup animation
                    Thread.sleep(800);
                }
            }
        } catch (Exception e) {
            // No popup found, move on immediately
        } finally {
            // Crucial: Restore original implicit wait (e.g., 10 or 20 seconds from your config)
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }
    }
    
    /**
     * Handle iOS permission popups
     * Common iOS permission button texts: "Allow", "OK", "Don't Allow", etc.
     */
    private static void handleIOSPermissions() {
        AppiumDriver driver = DriverManager.getDriver();
        
        // Common iOS permission button texts
        String[] allowButtonTexts = {
            "Allow", "OK", "Yes", "Accept"
        };
        
        // Try to find and click permission buttons
        for (String buttonText : allowButtonTexts) {
            try {
                // iOS XCUITest locators
                List<WebElement> buttons = driver.findElements(By.xpath(
                    "//XCUIElementTypeButton[@name='" + buttonText + "'] | " +
                    "//XCUIElementTypeButton[contains(@name, '" + buttonText + "')] | " +
                    "//XCUIElementTypeButton[@label='" + buttonText + "']"
                ));
                
                for (WebElement button : buttons) {
                    if (button.isDisplayed()) {
                        button.click();
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                        break;
                    }
                }
            } catch (Exception e) {
                // Continue trying other button texts
            }
        }
    }
    
    /**
     * Handle a specific permission popup by button text
     * @param buttonText Text on the button to click
     * @return true if permission popup was handled
     */
    public static boolean handlePermissionByButtonText(String buttonText) {
        AppiumDriver driver = DriverManager.getDriver();
        Platform platform = AppConfig.getPlatform();
        
        try {
            By locator;
            if (platform == Platform.ANDROID) {
                locator = By.xpath(
                    "//android.widget.Button[@text='" + buttonText + "'] | " +
                    "//android.widget.Button[contains(@text, '" + buttonText + "')]"
                );
            } else {
                locator = By.xpath(
                    "//XCUIElementTypeButton[@name='" + buttonText + "'] | " +
                    "//XCUIElementTypeButton[contains(@name, '" + buttonText + "')]"
                );
            }
            
            WebElement button = WaitStrategy.waitForElementPresent(locator, PERMISSION_TIMEOUT);
            if (button != null && button.isDisplayed()) {
                button.click();
                return true;
            }
        } catch (Exception e) {
            // Permission popup not found or already dismissed
        }
        
        return false;
    }
}

