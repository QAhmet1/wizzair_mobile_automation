package com.wizzair.framework.enums;

/**
 * Enum representing supported mobile platforms
 */
public enum Platform {
    ANDROID("Android"),
    IOS("iOS");

    private final String value;

    Platform(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static Platform fromString(String platform) {
        for (Platform p : Platform.values()) {
            if (p.value.equalsIgnoreCase(platform)) {
                return p;
            }
        }
        throw new IllegalArgumentException("Unsupported platform: " + platform);
    }
}

