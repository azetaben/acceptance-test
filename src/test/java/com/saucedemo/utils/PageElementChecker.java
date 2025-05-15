package com.saucedemo.utils;

import com.saucedemo.webdriverutilities.WebDrv;
import org.apache.log4j.LogManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class PageElementChecker {

    private static final org.apache.log4j.Logger log = LogManager.getLogger(PageElementChecker.class);
    private WebDriver driver = WebDrv.getInstance().getWebDriver();

    public PageElementChecker(WebDriver driver) {
        this.driver = driver;
    }

    // Method to check for broken links
    public void checkBrokenLinks() {
        List<WebElement> links = driver.findElements(By.tagName("a"));
        for (WebElement link : links) {
            String url = link.getDomAttribute("href");
            log.info("Checking link: " + url);
            System.out.println("Checking link: " + url);
            log.info("Checking link: " + url);
            if (url != null && !url.isEmpty()) {
                verifyLink(url);
                log.info("Checking link: " + url);
            }
        }
    }

    // Method to verify the link status
    private void verifyLink(String linkUrl) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(linkUrl).openConnection();
            httpURLConnection.setRequestMethod("HEAD");
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode >= 400) {
                System.out.println("Broken link: " + linkUrl + " - Response Code: " + responseCode);
                log.info("Broken link: " + linkUrl + " - Response Code: " + responseCode);
            } else {
                System.out.println("Valid link: " + linkUrl + " - Response Code: " + responseCode);
                log.info("Valid link: " + linkUrl + " - Response Code: " + responseCode);
            }
        } catch (IOException e) {
            System.out.println("Error checking link: " + linkUrl + " - " + e.getMessage());
            log.error("Error checking link: " + linkUrl + " - " + e.getMessage());
        }
    }

    // Method to find buttons on the page
    public void findButtons() {
        List<WebElement> buttons = driver.findElements(By.tagName("button"));
        log.info("Found " + buttons.size() + " buttons on the page.");


        for (WebElement button : buttons) {
            log.info("Button type: " + button.getDomAttribute("type"));
            log.info("Button text: " + button.getText());
        }
    }

    // Method to find input fields on the page
    public void findInputFields() {
        List<WebElement> inputFields = driver.findElements(By.tagName("input"));
        System.out.println("Found " + inputFields.size() + " input fields on the page.");
        log.info("Found " + inputFields.size() + " input fields on the page.");
        for (WebElement inputField : inputFields) {
            System.out.println("Input field type: " + inputField.getDomAttribute("type"));
            log.info("Input field type: " + inputField.getDomAttribute("type"));
        }
    }

    public void imageValidation() {
        // Find all images on the page
        List<WebElement> images = driver.findElements(By.tagName("img"));
        // Iterate over each image and validate its source attribute
        for (WebElement image : images) {
            String src = image.getDomAttribute("src");
            assert src != null;
            if (!src.startsWith("data:image")) {
                System.out.println("Image source: " + src);
                log.info("Image source: " + src);

            }
        }
        // Print the total number of images found on the page
        System.out.println("Found " + images.size() + " images on the page.");
        log.info("Found " + images.size() + " images on the page.");

    }
}
