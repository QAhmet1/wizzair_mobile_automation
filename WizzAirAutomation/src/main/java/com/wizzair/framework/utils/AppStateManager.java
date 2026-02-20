package com.wizzair.framework.utils;

import com.wizzair.framework.config.AppConfig;
import com.wizzair.framework.drivers.DriverManager;
import io.appium.java_client.AppiumDriver;

/**
 * Utility class for managing app state (background/foreground)
 * Essential for testing app resume scenarios
 */
public class AppStateManager {
    
    /**
     * Send app to background for specified duration
     * @param seconds Duration in seconds to keep app in background
     */
    public static void sendAppToBackground(int seconds) {
        AppiumDriver driver = DriverManager.getDriver();
        driver.runAppInBackground(java.time.Duration.ofSeconds(seconds));
    }
    
    /**
     * Send app to background using configured duration
     */
    public static void sendAppToBackground() {
        sendAppToBackground(AppConfig.getBackgroundDuration());
    }
    
    /**
     * Activate app (bring to foreground)
     */
    public static void activateApp() {
        AppiumDriver driver = DriverManager.getDriver();
        String appPackage = AppConfig.getAndroidAppPackage();
        String bundleId = AppConfig.getIosBundleId();
        
        if (appPackage != null && !appPackage.isEmpty()) {
            driver.activateApp(appPackage);
        } else if (bundleId != null && !bundleId.isEmpty()) {
            driver.activateApp(bundleId);
        }
    }
    
    /**
     * Terminate app
     */
    public static void terminateApp() {
        AppiumDriver driver = DriverManager.getDriver();
        String appPackage = AppConfig.getAndroidAppPackage();
        String bundleId = AppConfig.getIosBundleId();
        
        if (appPackage != null && !appPackage.isEmpty()) {
            driver.terminateApp(appPackage);
        } else if (bundleId != null && !bundleId.isEmpty()) {
            driver.terminateApp(bundleId);
        }
    }
    
    /**
     * Check if app is installed
     * @return true if app is installed
     */
    public static boolean isAppInstalled() {
        AppiumDriver driver = DriverManager.getDriver();
        String appPackage = AppConfig.getAndroidAppPackage();
        String bundleId = AppConfig.getIosBundleId();
        
        if (appPackage != null && !appPackage.isEmpty()) {
            return ((io.appium.java_client.android.AndroidDriver) driver).isAppInstalled(appPackage);
        } else if (bundleId != null && !bundleId.isEmpty()) {
            return ((io.appium.java_client.ios.IOSDriver) driver).isAppInstalled(bundleId);
        }
        return false;
    }
}

