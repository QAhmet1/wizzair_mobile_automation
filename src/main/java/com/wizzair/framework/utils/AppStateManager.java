
package com.wizzair.framework.utils;


import com.wizzair.framework.config.AppConfig;
import com.wizzair.framework.drivers.DriverManager;
import io.appium.java_client.InteractsWithApps;
import java.time.Duration;

/**
 * Utility class for managing app state (background/foreground)
 * Essential for testing app resume scenarios
 */
public class AppStateManager {

    /**
     * Helper method to cast driver to InteractsWithApps for app management
     * @return Casted driver providing app interaction methods
     */
    private static InteractsWithApps getAppInteractableDriver() {
        return (InteractsWithApps) DriverManager.getDriver();
    }

    /**
     * Send app to background for specified duration
     * @param seconds Duration in seconds to keep app in background
     */
    public static void sendAppToBackground(int seconds) {
        getAppInteractableDriver().runAppInBackground(Duration.ofSeconds(seconds));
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
        String appPackage = AppConfig.getAndroidAppPackage();
        String bundleId = AppConfig.getIosBundleId();

        if (appPackage != null && !appPackage.isEmpty()) {
            getAppInteractableDriver().activateApp(appPackage);
        } else if (bundleId != null && !bundleId.isEmpty()) {
            getAppInteractableDriver().activateApp(bundleId);
        }
    }

    /**
     * Terminate app
     */
    public static void terminateApp() {
        String appPackage = AppConfig.getAndroidAppPackage();
        String bundleId = AppConfig.getIosBundleId();

        if (appPackage != null && !appPackage.isEmpty()) {
            getAppInteractableDriver().terminateApp(appPackage);
        } else if (bundleId != null && !bundleId.isEmpty()) {
            getAppInteractableDriver().terminateApp(bundleId);
        }
    }

    /**
     * Check if app is installed
     * @return true if app is installed
     */
    public static boolean isAppInstalled() {
        String appPackage = AppConfig.getAndroidAppPackage();
        String bundleId = AppConfig.getIosBundleId();

        if (appPackage != null && !appPackage.isEmpty()) {
            return getAppInteractableDriver().isAppInstalled(appPackage);
        } else if (bundleId != null && !bundleId.isEmpty()) {
            return getAppInteractableDriver().isAppInstalled(bundleId);
        }
        return false;
    }
}
