package com.saucedemo.webdriverutilities;

import com.saucedemo.utils.PathUtil;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.openqa.selenium.safari.SafariDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Properties;

public class WebDrv {
    private static WebDrv instance = null;
    private WebDriver webDriver;
    private String browserType;

    private WebDrv() {
        loadConfig();
    }

    public static WebDrv getInstance() {
        if (instance == null) {
            instance = new WebDrv();
        }
        return instance;
    }

    public static void setInstance() {
        instance = null;
    }

    private void loadConfig() {
        Properties properties = new Properties();

        try (FileInputStream input = new FileInputStream(PathUtil.getConfigPropertiesPath())) {
            properties.load(input);
            this.browserType = properties.getProperty("browserType");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public WebDriver openBrowser(String url) {
        if (browserType.equalsIgnoreCase("chrome")) {
            HashMap<String, Object> chromePrefs = new HashMap<>();
            chromePrefs.put("profile.default_content_settings.popups", false);
            chromePrefs.put("download.prompt_for_download", false);
            chromePrefs.put("safebrowsing.enabled", false);
            // --- Password manager related preferences ---
            // Disables the "Save password" prompt
            chromePrefs.put("credentials_enable_service", false);
            // Disables the password manager features more broadly
            chromePrefs.put("profile.password_manager_enabled", false);
            // *** This is the key preference to stop the "Change your password" alert for breached passwords ***
            chromePrefs.put("profile.password_manager_leak_detection", false);
            ChromeOptions chromeOptions = new ChromeOptions();
            chromeOptions.setExperimentalOption("prefs", chromePrefs);
            chromeOptions.addArguments("--disable-infobars");
            chromeOptions.addArguments("--disable-dev-shm-usage");
            chromeOptions.addArguments("--no-sandbox");
            chromeOptions.addArguments("--window-size=1920,1080");
            chromeOptions.addArguments("--disable-extensions");
            chromeOptions.addArguments("--start-maximized");
            chromeOptions.addArguments("--disable-gpu");
            chromeOptions.addArguments("--whitelisted-ips");
            chromeOptions.addArguments("--ignore-certificate-errors");
            chromeOptions.addArguments("--test-type");
            chromeOptions.addArguments("--disable-notifications");
            chromeOptions.addArguments("--disable-popup-blocking");
            chromeOptions.addArguments("--disable-default-apps");
            chromeOptions.addArguments("disable-infobars"); // Deprecated but sometimes still works
            chromeOptions.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
            chromeOptions.setExperimentalOption("useAutomationExtension", false);
            webDriver = new ChromeDriver(chromeOptions);
        } else if (browserType.equalsIgnoreCase("firefox")) {
            FirefoxOptions firefoxOptions = new FirefoxOptions();
            webDriver = new FirefoxDriver(firefoxOptions);
        } else if (browserType.equalsIgnoreCase("edge")) {
            EdgeOptions edgeOptions = new EdgeOptions();
            // You can set Edge preferences here if needed
            webDriver = new EdgeDriver(edgeOptions);
        } else if (browserType.equalsIgnoreCase("internet explorer")) {
            InternetExplorerOptions ieOptions = new InternetExplorerOptions();
            ieOptions.setCapability("ignoreProtectedModeSettings", true);
            ieOptions.setCapability("requireWindowFocus", true);
            webDriver = new InternetExplorerDriver(ieOptions);
        } else if (browserType.equalsIgnoreCase("safari")) {
            webDriver = new SafariDriver();
        } else {
            throw new IllegalArgumentException("Browser type not supported: " + browserType);
        }

        webDriver.get(url);
        return webDriver;
    }

    public WebDriver getWebDriver() {
        return webDriver;
    }
}