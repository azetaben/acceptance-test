package com.saucedemo.configReader;

import com.saucedemo.utils.PathUtil;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private Properties properties;

    public ConfigReader() {
        properties = new Properties();
        String configFilePath = PathUtil.getConfigPropertiesPath();

        try (InputStream input = new FileInputStream(configFilePath)) {
            properties.load(input);
            System.out.println("Successfully loaded configuration from: " + configFilePath);
        } catch (IOException ex) {
            System.err.println("Error loading configuration file: " + configFilePath);
            ex.printStackTrace();
            throw new RuntimeException("Failed to load configuration properties from " + configFilePath, ex);
        }
    }

    // Example usage
    public static void main(String[] args) {
        ConfigReader config = new ConfigReader();
        System.out.println("Browser: " + config.getProperty("browserType"));
        System.out.println("URL: " + config.getProperty("url"));
        System.out.println("Login URL: " + config.getProperty("login_url"));
        System.out.println("Standard User: " + config.getProperty("standard_user"));
        System.out.println("Locked Out User: " + config.getProperty("locked_out_user"));
        System.out.println("Problem User: " + config.getProperty("problem_user"));
        System.out.println("Performance Glitch User: " + config.getProperty("performance_glitch_user"));
        System.out.println("Username: " + config.getProperty("username"));
        System.out.println("Password: " + config.getProperty("password"));
        System.out.println("ImplicitWaitTime: " + config.getProperty("implicitWaitTimeout"));
        System.out.println("ExplicitWaitTimeout: " + config.getProperty("explicitWaitTimeout"));
        System.out.println("PageLoadTimeOut: " + config.getProperty("pageLoadTimeOut"));
    }

    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            System.err.println("Property not found: " + key + " in " + PathUtil.getConfigPropertiesPath());
        }
        return value;
    }


}