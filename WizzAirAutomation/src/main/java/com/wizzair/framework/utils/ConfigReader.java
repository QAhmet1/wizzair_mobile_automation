package com.wizzair.framework.utils;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

/**
 * Configuration reader utility class
 * Loads properties from configuration files with support for default values
 */
public class ConfigReader {
    private static Properties properties = new Properties();
    private static boolean initialized = false;

    /**
     * Initialize configuration by loading properties file
     * Supports loading from classpath or file system
     */
    private static void initialize() {
        if (initialized) {
            return;
        }
        
        try {
            // Try to load from classpath first (for JAR execution)
            InputStream classpathStream = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties");
            
            if (classpathStream != null) {
                properties.load(classpathStream);
                classpathStream.close();
            } else {
                // Fallback to file system
                FileInputStream file = new FileInputStream("src/test/resources/config.properties");
                properties.load(file);
                file.close();
            }
            
            // Override with system properties if present (for CI/CD)
            Properties systemProps = System.getProperties();
            for (String key : systemProps.stringPropertyNames()) {
                if (key.startsWith("app.") || key.startsWith("platform.") || 
                    key.startsWith("device.") || key.startsWith("appium.")) {
                    properties.setProperty(key, systemProps.getProperty(key));
                }
            }
            
            initialized = true;
        } catch (Exception e) {
            throw new RuntimeException("Failed to load configuration file", e);
        }
    }

    /**
     * Get property value by key
     * @param key Property key
     * @return Property value or null if not found
     */
    public static String getProperty(String key) {
        initialize();
        return properties.getProperty(key);
    }

    /**
     * Get property value by key with default value
     * @param key Property key
     * @param defaultValue Default value if key not found
     * @return Property value or default value
     */
    public static String getProperty(String key, String defaultValue) {
        initialize();
        return properties.getProperty(key, defaultValue);
    }

    /**
     * Set property value (useful for runtime configuration)
     * @param key Property key
     * @param value Property value
     */
    public static void setProperty(String key, String value) {
        initialize();
        properties.setProperty(key, value);
    }
}