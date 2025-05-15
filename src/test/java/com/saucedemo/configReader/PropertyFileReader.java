package com.saucedemo.configReader;

import com.saucedemo.helperUtilities.resource.ResourceHelper;
import com.saucedemo.utils.IconfigReader;
import com.saucedemo.utils.PathUtil;
import org.apache.log4j.Level;

import java.util.Properties;

public class PropertyFileReader implements IconfigReader {

    private Properties prop = null;

    public PropertyFileReader() {
        prop = new Properties();
        try {
            prop.load(ResourceHelper.getResourcePathInputStream(PathUtil.getConfigPropertiesPath()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getUserName() {
        return prop.getProperty("username");
    }

    public String getPassword() {
        return prop.getProperty("password");
    }

    public String getWebsite() {
        return prop.getProperty("url");
    }

    public int getPageLoadTimeOut() {
        return Integer.parseInt(prop.getProperty("pageLoadTimeOut"));
    }

    public int getImplicitWait() {
        return Integer.parseInt(prop.getProperty("implicitWaitTimeout"));
    }

    public int getExplicitWait() {
        return Integer.parseInt(prop.getProperty("explicitWaitTimeout"));
    }

    public Level getLoggerLevel() {

        return switch (prop.getProperty("Logger.Level")) {
            case "DEBUG" -> Level.DEBUG;
            case "INFO" -> Level.INFO;
            case "WARN" -> Level.WARN;
            case "ERROR" -> Level.ERROR;
            case "FATAL" -> Level.FATAL;
            default -> Level.ALL;
        };
    }
}
