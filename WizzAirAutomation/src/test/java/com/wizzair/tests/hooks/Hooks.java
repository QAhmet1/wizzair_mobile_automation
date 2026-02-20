package com.wizzair.tests.hooks;

import com.wizzair.framework.drivers.DriverFactory;
import com.wizzair.framework.drivers.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Cucumber hooks for test setup and teardown
 * Supports parallel execution with ThreadLocal driver management
 */
public class Hooks {

    /**
     * Setup method that runs before each scenario
     * Initializes Appium driver based on configuration
     * Order 0 ensures it runs before other Before hooks
     */
    @Before(order = 0)
    public void setUp(Scenario scenario) {
        System.out.println("Starting scenario: " + scenario.getName());
        System.out.println("Thread ID: " + Thread.currentThread().getId());
        
        // Create driver instance using configuration (no hardcoded values)
        DriverManager.setDriver(DriverFactory.createInstance());
        
        if (DriverManager.getDriver() == null) {
            throw new RuntimeException("Failed to initialize Appium driver for thread: " + 
                Thread.currentThread().getId());
        }
        
        System.out.println("Driver initialized successfully for thread: " + 
            Thread.currentThread().getId());
    }

    /**
     * Teardown method that runs after each scenario
     * Takes screenshot on failure and quits driver
     * @param scenario Current test scenario
     */
    @After(order = 0)
    public void tearDown(Scenario scenario) {
        System.out.println("Finishing scenario: " + scenario.getName());
        
        // Take screenshot on failure
        if (scenario.isFailed()) {
            try {
                TakesScreenshot screenshot = (TakesScreenshot) DriverManager.getDriver();
                byte[] screenshotBytes = screenshot.getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshotBytes, "image/png", "Screenshot on failure");
                System.out.println("Screenshot captured for failed scenario: " + scenario.getName());
            } catch (Exception e) {
                System.err.println("Failed to capture screenshot: " + e.getMessage());
            }
        }
        
        // Quit driver and clean up ThreadLocal
        DriverManager.quitDriver();
        System.out.println("Driver quit for thread: " + Thread.currentThread().getId());
    }
}