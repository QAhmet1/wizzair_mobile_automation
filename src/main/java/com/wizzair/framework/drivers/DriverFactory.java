package com.wizzair.framework.drivers;

import com.wizzair.framework.config.AppConfig;
import com.wizzair.framework.enums.AutomationName;
import com.wizzair.framework.enums.Platform;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * Factory class for creating Appium driver instances
 * Supports both Android and iOS platforms with configuration-driven setup
 */
public class DriverFactory {
    
    /**
     * Creates an Appium driver instance based on platform configuration
     * All configuration values are read from AppConfig (no hardcoded values)
     * 
     * @return AppiumDriver instance configured for the specified platform
     */
    public static AppiumDriver createInstance() {
        Platform platform = AppConfig.getPlatform();
        DesiredCapabilities caps = buildCapabilities(platform);
        URL serverUrl = buildServerUrl();
        
        try {
            if (platform == Platform.ANDROID) {
                AndroidDriver driver = new AndroidDriver(serverUrl, caps);
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(AppConfig.getImplicitWait()));
                return driver;
            } else {
                IOSDriver driver = new IOSDriver(serverUrl, caps);
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(AppConfig.getImplicitWait()));
                return driver;
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize Appium Driver for platform: " + platform, e);
        }
    }
    
    /**
     * Builds DesiredCapabilities based on platform
     * @param platform Target platform (Android or iOS)
     * @return Configured DesiredCapabilities object
     */
    private static DesiredCapabilities buildCapabilities(Platform platform) {
        DesiredCapabilities caps = new DesiredCapabilities();
        
        // Common capabilities
        caps.setCapability("platformName", platform.getValue());
        caps.setCapability("appium:deviceName", AppConfig.getDeviceName());
        caps.setCapability("appium:udid", AppConfig.getUdid());
        caps.setCapability("appium:automationName", 
            platform == Platform.ANDROID 
                ? AutomationName.UI_AUTOMATOR_2.getValue() 
                : AutomationName.XCUITEST.getValue());
        
        // Reset configuration
        caps.setCapability("appium:noReset", AppConfig.isNoReset());
        caps.setCapability("appium:fullReset", AppConfig.isFullReset());
        
        // Platform-specific capabilities
        if (platform == Platform.ANDROID) {
            caps.setCapability("appium:appPackage", AppConfig.getAndroidAppPackage());
            caps.setCapability("appium:appActivity", AppConfig.getAndroidAppActivity());
            caps.setCapability("appium:appWaitActivity", AppConfig.getAndroidAppWaitActivity());
            caps.setCapability("appium:uiautomator2ServerInstallTimeout", 
                AppConfig.getUiautomator2ServerInstallTimeout());
            caps.setCapability("appium:adbExecTimeout", AppConfig.getAdbExecTimeout());
            // Force the app to start from the beginning
            caps.setCapability("appium:forceAppLaunch", true);
            caps.setCapability("appium:shouldTerminateApp", true);
            
            // Optional: Set app path if provided
            String appPath = AppConfig.getAppPath();
            if (appPath != null && !appPath.isEmpty()) {
                caps.setCapability("appium:app", appPath);
            }
        } else {
            caps.setCapability("appium:bundleId", AppConfig.getIosBundleId());
            
            // Optional: Set app path if provided
            String appPath = AppConfig.getAppPath();
            if (appPath != null && !appPath.isEmpty()) {
                caps.setCapability("appium:app", appPath);
            }
        }
        
        return caps;
    }
    
    /**
     * Builds Appium server URL from configuration
     * @return URL object pointing to Appium server
     */
    private static URL buildServerUrl() {
        try {
            String serverUrl = AppConfig.getAppiumServerUrl();
            if (serverUrl == null || serverUrl.isEmpty()) {
                // Fallback to default if not configured
                int port = AppConfig.getAppiumServerPort();
                serverUrl = "http://127.0.0.1:" + port;
            }
            return new URL(serverUrl);
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Appium server URL configuration", e);
        }
    }
}