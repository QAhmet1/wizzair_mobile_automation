package com.wizzair.framework.utils;

import com.wizzair.framework.config.AppConfig;
import com.wizzair.framework.drivers.DriverManager;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.time.Duration;
import java.util.List;
import java.util.function.Function;

/**
 * Utility class for implementing various wait strategies
 * Provides explicit waits without hardcoded sleep statements
 */
public class WaitStrategy {
    
    /**
     * Wait for element to be visible
     * @param element WebElement to wait for
     * @param timeoutSeconds Timeout in seconds (uses default if null)
     * @return Visible WebElement
     */
    public static WebElement waitForElementVisible(WebElement element, Integer timeoutSeconds) {
        int timeout = timeoutSeconds != null ? timeoutSeconds : AppConfig.getDefaultTimeout();
        Wait<AppiumDriver> wait = new FluentWait<>(DriverManager.getDriver())
            .withTimeout(Duration.ofSeconds(timeout))
            .pollingEvery(Duration.ofMillis(500))
            .ignoring(Exception.class);
        
        return wait.until(driver -> {
            if (element.isDisplayed()) {
                return element;
            }
            return null;
        });
    }
    
    /**
     * Wait for element to be clickable
     * @param element WebElement to wait for
     * @param timeoutSeconds Timeout in seconds
     * @return Clickable WebElement
     */
    public static WebElement waitForElementClickable(WebElement element, Integer timeoutSeconds) {
        int timeout = timeoutSeconds != null ? timeoutSeconds : AppConfig.getDefaultTimeout();
        return new org.openqa.selenium.support.ui.WebDriverWait(
            DriverManager.getDriver(), 
            Duration.ofSeconds(timeout)
        ).until(ExpectedConditions.elementToBeClickable(element));
    }
    
    /**
     * Wait for element to be present using locator
     * @param locator By locator
     * @param timeoutSeconds Timeout in seconds
     * @return WebElement when found
     */
    public static WebElement waitForElementPresent(By locator, Integer timeoutSeconds) {
        int timeout = timeoutSeconds != null ? timeoutSeconds : AppConfig.getDefaultTimeout();
        return new org.openqa.selenium.support.ui.WebDriverWait(
            DriverManager.getDriver(), 
            Duration.ofSeconds(timeout)
        ).until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    
    /**
     * Wait for element to disappear
     * @param element WebElement that should disappear
     * @param timeoutSeconds Timeout in seconds
     * @return true if element disappeared
     */
    public static boolean waitForElementInvisible(WebElement element, Integer timeoutSeconds) {
        int timeout = timeoutSeconds != null ? timeoutSeconds : AppConfig.getDefaultTimeout();
        return new org.openqa.selenium.support.ui.WebDriverWait(
            DriverManager.getDriver(), 
            Duration.ofSeconds(timeout)
        ).until(ExpectedConditions.invisibilityOf(element));
    }
    
    /**
     * Wait for custom condition using FluentWait
     * @param condition Function that returns the expected result
     * @param timeoutSeconds Timeout in seconds
     * @param <T> Return type of the condition
     * @return Result of the condition
     */
    public static <T> T waitForCondition(Function<AppiumDriver, T> condition, Integer timeoutSeconds) {
        int timeout = timeoutSeconds != null ? timeoutSeconds : AppConfig.getDefaultTimeout();
        Wait<AppiumDriver> wait = new FluentWait<>(DriverManager.getDriver())
            .withTimeout(Duration.ofSeconds(timeout))
            .pollingEvery(Duration.ofMillis(500))
            .ignoring(Exception.class);
        
        return wait.until(condition);
    }
    
    /**
     * Wait for at least one element from a list to be visible
     * Useful for dynamic lists with infinite scroll
     * @param elements List of WebElements
     * @param timeoutSeconds Timeout in seconds
     * @return First visible element found
     */
    public static WebElement waitForAnyElementVisible(List<WebElement> elements, Integer timeoutSeconds) {
        int timeout = timeoutSeconds != null ? timeoutSeconds : AppConfig.getDefaultTimeout();
        return waitForCondition(driver -> {
            for (WebElement element : elements) {
                try {
                    if (element.isDisplayed()) {
                        return element;
                    }
                } catch (Exception e) {
                    // Continue checking other elements
                }
            }
            return null;
        }, timeout);
    }
    
    /**
     * Wait for text to be present in element
     * @param element WebElement containing text
     * @param expectedText Expected text content
     * @param timeoutSeconds Timeout in seconds
     * @return true if text is present
     */
    public static boolean waitForTextInElement(WebElement element, String expectedText, Integer timeoutSeconds) {
        int timeout = timeoutSeconds != null ? timeoutSeconds : AppConfig.getDefaultTimeout();
        return new org.openqa.selenium.support.ui.WebDriverWait(
            DriverManager.getDriver(), 
            Duration.ofSeconds(timeout)
        ).until(ExpectedConditions.textToBePresentInElement(element, expectedText));
    }
}

