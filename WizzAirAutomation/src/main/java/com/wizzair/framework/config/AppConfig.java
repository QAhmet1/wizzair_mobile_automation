package com.wizzair.framework.config;

import com.wizzair.framework.enums.Platform;
import com.wizzair.framework.utils.ConfigReader;

/**
 * Application configuration class that loads all configuration properties
 * No hardcoded values - everything is read from configuration files
 */
public class AppConfig {
    
    // Platform configuration
    public static Platform getPlatform() {
        return Platform.fromString(ConfigReader.getProperty("platform"));
    }
    
    public static String getDeviceName() {
        return ConfigReader.getProperty("device.name");
    }
    
    public static String getUdid() {
        return ConfigReader.getProperty("device.udid");
    }
    
    public static String getAppiumServerUrl() {
        return ConfigReader.getProperty("appium.server.url");
    }
    
    public static int getAppiumServerPort() {
        return Integer.parseInt(ConfigReader.getProperty("appium.server.port"));
    }
    
    // App configuration
    public static String getAndroidAppPackage() {
        return ConfigReader.getProperty("android.app.package");
    }
    
    public static String getAndroidAppActivity() {
        return ConfigReader.getProperty("android.app.activity");
    }
    
    public static String getAndroidAppWaitActivity() {
        return ConfigReader.getProperty("android.app.wait.activity", "*");
    }
    
    public static String getIosBundleId() {
        return ConfigReader.getProperty("ios.bundle.id");
    }
    
    public static String getAppPath() {
        Platform platform = getPlatform();
        return platform == Platform.ANDROID 
            ? ConfigReader.getProperty("android.app.path", "")
            : ConfigReader.getProperty("ios.app.path", "");
    }
    
    // Timeout configuration
    public static int getDefaultTimeout() {
        return Integer.parseInt(ConfigReader.getProperty("timeout.default", "30"));
    }
    
    public static int getShortTimeout() {
        return Integer.parseInt(ConfigReader.getProperty("timeout.short", "5"));
    }
    
    public static int getLongTimeout() {
        return Integer.parseInt(ConfigReader.getProperty("timeout.long", "60"));
    }
    
    public static int getImplicitWait() {
        return Integer.parseInt(ConfigReader.getProperty("timeout.implicit", "10"));
    }
    
    // Driver configuration
    public static boolean isNoReset() {
        return Boolean.parseBoolean(ConfigReader.getProperty("driver.no.reset", "true"));
    }
    
    public static boolean isFullReset() {
        return Boolean.parseBoolean(ConfigReader.getProperty("driver.full.reset", "false"));
    }
    
    public static int getAdbExecTimeout() {
        return Integer.parseInt(ConfigReader.getProperty("android.adb.exec.timeout", "60000"));
    }
    
    public static int getUiautomator2ServerInstallTimeout() {
        return Integer.parseInt(ConfigReader.getProperty("android.uiautomator2.server.install.timeout", "60000"));
    }
    
    // Deep link configuration
    public static String getDeepLinkBaseUrl() {
        return ConfigReader.getProperty("deeplink.base.url", "https://wizzair.com");
    }
    
    // Test data configuration
    public static String getTestDataPath() {
        return ConfigReader.getProperty("test.data.path", "src/test/resources/testdata");
    }
    
    // Reporting configuration
    public static String getScreenshotPath() {
        return ConfigReader.getProperty("screenshot.path", "target/screenshots");
    }
    
    public static boolean isScreenshotOnFailure() {
        return Boolean.parseBoolean(ConfigReader.getProperty("screenshot.on.failure", "true"));
    }
    
    // Parallel execution configuration
    public static int getThreadCount() {
        return Integer.parseInt(ConfigReader.getProperty("parallel.thread.count", "4"));
    }
    
    // Background/Resume test configuration
    public static int getBackgroundDuration() {
        return Integer.parseInt(ConfigReader.getProperty("background.duration.seconds", "30"));
    }
}

