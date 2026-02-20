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
        
        // Common Android permission button locators
        String[] allowButtonTexts = {
            "Allow", "ALLOW", "While using the app", "While using the app only",
            "OK", "Yes", "Accept", "Grant"
        };
        
        // Try to find and click permission buttons
        for (String buttonText : allowButtonTexts) {
            try {
                // Try by text
                List<WebElement> buttons = driver.findElements(By.xpath(
                    "//android.widget.Button[@text='" + buttonText + "'] | " +
                    "//android.widget.Button[contains(@text, '" + buttonText + "')] | " +
                    "//*[@text='" + buttonText + "']"
                ));
                
                for (WebElement button : buttons) {
                    if (button.isDisplayed()) {
                        button.click();
                        // Wait a bit for next permission dialog if any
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
        
        // Also try by resource ID (common Android permission IDs)
        String[] resourceIds = {
            "com.android.packageinstaller:id/permission_allow_button",
            "com.android.permissioncontroller:id/permission_allow_button",
            "android:id/button1" // Generic OK button
        };
        
        for (String resourceId : resourceIds) {
            try {
                WebElement button = driver.findElement(By.id(resourceId));
                if (button.isDisplayed()) {
                    button.click();
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Exception e) {
                // Continue trying other resource IDs
            }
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

