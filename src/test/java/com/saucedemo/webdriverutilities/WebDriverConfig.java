package com.saucedemo.webdriverutilities;

import com.saucedemo.userTestData.UserTestData;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class WebDriverConfig {

    private final WebDriver webDriver;

    public WebDriverConfig(WebDriver webDriver) {
        this.webDriver = webDriver;
    }

    // The 'caps' and 'webDriver' parameters here are not effectively used as webDriver is re-instantiated.
    // The 'url' parameter is also not used in this method.
    // Consider refactoring this method if its intent is different.
    // For now, focusing on the ChromeOptions part.
    public static WebDriver configureAndOpenBrowser(String url, org.openqa.selenium.remote.DesiredCapabilities caps, WebDriver webDriver) {
        // The passed 'webDriver' instance is immediately overwritten.
        // The passed 'caps' are not used to initialize ChromeDriver here.
        webDriver = new ChromeDriver(createChromeOptions());
        // If you intend to navigate to the URL, you'd do it here:
        // if (url != null && !url.isEmpty()) {
        //     webDriver.get(url);
        // }
        return webDriver;
    }

    private static ChromeOptions createChromeOptions() {
        ChromeOptions chromeOptions = new ChromeOptions();

        // Apply preferences directly to ChromeOptions
        chromeOptions.setExperimentalOption("prefs", createChromePreferences());

        // Existing arguments
        chromeOptions.addArguments("--disable-dev-shm-usage");
        // chromeOptions.addArguments("--auto-open-devtools-for-tabs"); // Often for debugging, can be removed for regular runs
        chromeOptions.addArguments("--no-sandbox");
        chromeOptions.addArguments("--window-size=1920,1080");
        chromeOptions.addArguments("--disable-extensions");
        chromeOptions.addArguments("--start-maximized");
        chromeOptions.addArguments("--disable-gpu"); // Good for headless, sometimes useful for headed too
        chromeOptions.addArguments("--whitelisted-ips"); // Be cautious with this, ensure it's necessary
        chromeOptions.addArguments("--ignore-certificate-errors"); // Use with caution, security risk

        // Optional: To prevent "Chrome is being controlled by automated test software" infobar
        chromeOptions.addArguments("disable-infobars"); // Deprecated but sometimes still works
        chromeOptions.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        chromeOptions.setExperimentalOption("useAutomationExtension", false);


        //chromeOptions.addArguments("--headless");
        return chromeOptions;
    }

    private static Map<String, Object> createChromePreferences() { // Changed return type to Map for better practice
        HashMap<String, Object> chromePrefs = new HashMap<>(); // Use diamond operator
        chromePrefs.put("download.prompt_for_download", false);
        chromePrefs.put("download.default_directory", UserTestData.APPLICATIONS_DOWNLOAD_FILEPATH);
        // --- Password manager related preferences ---
        // Disables the "Save password" prompt
        chromePrefs.put("credentials_enable_service", false);
        // Disables the password manager features more broadly
        chromePrefs.put("profile.password_manager_enabled", false);
        // *** This is the key preference to stop the "Change your password" alert for breached passwords ***
        chromePrefs.put("profile.password_manager_leak_detection", false);
        chromePrefs.put("safebrowsing.enabled", false); // Disables Safe Browsing (use with caution, security risk)
        return chromePrefs;
    }

    public WebDriverConfig maximiseWindow() {
        webDriver.manage().window().maximize();
        return this;
    }

    public WebDriverConfig setPageLoadTimeout(Duration pageLoadTime) {
        webDriver.manage().timeouts().pageLoadTimeout(pageLoadTime);
        return this;
    }
}