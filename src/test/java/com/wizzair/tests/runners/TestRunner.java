package com.wizzair.tests.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider; // Bu import'u ekle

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
     * Added @DataProvider annotation to fix TestNGException
     */
    @Override
    @DataProvider(parallel = false) // Bu notasyonu eklemek zorunludur
    public Object[][] scenarios() {
        return super.scenarios();
    }
}