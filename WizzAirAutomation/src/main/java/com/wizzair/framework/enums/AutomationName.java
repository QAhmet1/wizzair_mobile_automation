package com.wizzair.framework.enums;

/**
 * Enum for Appium automation names
 */
public enum AutomationName {
    UI_AUTOMATOR_2("UiAutomator2"),
    XCUITEST("XCUITest");

    private final String value;

    AutomationName(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
 }
}

