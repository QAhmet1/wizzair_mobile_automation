package com.wizzair.tests.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * Main test runner for executing Cucumber scenarios
 * Supports parallel execution via TestNG DataProvider
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.wizzair.tests.steps", "com.wizzair.tests.hooks"},
        plugin = {
            "pretty",
            "html:target/cucumber-reports.html",
            "json:target/cucumber-reports/Cucumber.json",
            "junit:target/cucumber-reports/Cucumber.xml",
            "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        monochrome = true,
        publish = false
)
public class TestRunner extends AbstractTestNGCucumberTests {
    
    /**
     * Override scenarios method to enable parallel execution
     * Parallel execution is controlled by TestNG configuration in pom.xml
     */
    @Override
    public Object[][] scenarios() {
        return super.scenarios();
    }
}