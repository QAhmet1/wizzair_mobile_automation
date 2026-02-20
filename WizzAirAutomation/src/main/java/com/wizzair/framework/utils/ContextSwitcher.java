package com.wizzair.framework.utils;

import com.wizzair.framework.drivers.DriverManager;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebDriver;

import java.util.Set;

/**
 * Utility class for handling context switching between native and WebView
 * Essential for scenarios involving WebView interactions (e.g., payment forms)
 */
public class ContextSwitcher {
    
    /**
     * Switch to WebView context
     * @return true if switch was successful
     */
    public static boolean switchToWebView() {
        AppiumDriver driver = DriverManager.getDriver();
        Set<String> contexts = driver.getContextHandles();
        
        for (String context : contexts) {
            if (context.contains("WEBVIEW")) {
                driver.context(context);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Switch to native app context
     * @return true if switch was successful
     */
    public static boolean switchToNative() {
        AppiumDriver driver = DriverManager.getDriver();
        Set<String> contexts = driver.getContextHandles();
        
        for (String context : contexts) {
            if (!context.contains("WEBVIEW")) {
                driver.context(context);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Get current context name
     * @return Current context name
     */
    public static String getCurrentContext() {
        return DriverManager.getDriver().getContext();
    }
    
    /**
     * Get all available contexts
     * @return Set of context names
     */
    public static Set<String> getAllContexts() {
        return DriverManager.getDriver().getContextHandles();
    }
    
    /**
     * Wait for WebView context to be available
     * Useful when WebView loads asynchronously
     * @param timeoutSeconds Maximum wait time in seconds
     * @return true if WebView context becomes available
     */
    public static boolean waitForWebViewContext(int timeoutSeconds) {
        long startTime = System.currentTimeMillis();
        long timeoutMillis = timeoutSeconds * 1000L;
        
        while (System.currentTimeMillis() - startTime < timeoutMillis) {
            Set<String> contexts = getAllContexts();
            for (String context : contexts) {
                if (context.contains("WEBVIEW")) {
                    return true;
                }
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        return false;
    }
}

