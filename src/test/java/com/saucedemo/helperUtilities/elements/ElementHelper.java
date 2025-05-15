package com.saucedemo.helperUtilities.elements;

import com.saucedemo.helperUtilities.globalVar.GlobalVarsHelper;
import com.saucedemo.webdriverutilities.WebDrv;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ElementHelper {
    private static final Logger log = LogManager.getLogger(ElementHelper.class);
    WebDriver driver = WebDrv.getInstance().getWebDriver();
    private WebDriverWait wait;

    // Constructor to initialize WebDriver and WebDriverWait
    public ElementHelper(WebDriver driver, Duration timeout) {
        this.driver = driver;
        this.wait = new WebDriverWait(WebDrv.getInstance().getWebDriver(), Duration.ofSeconds(GlobalVarsHelper.getDefaultExplicitTimeout()));
    }

    // Method to check if an element is visible, enabled, and present
    public boolean isElementVisibleEnabledAndPresent(WebElement element) {
        try {
            // Wait for the element to be visible
            wait.until(ExpectedConditions.visibilityOf(element));
            // Check if the element is displayed (visible)
            boolean isDisplayed = element.isDisplayed();
            // Check if the element is enabled
            boolean isEnabled = element.isEnabled();
            return isDisplayed && isEnabled;
        } catch (Exception e) {
            // Handle any exceptions (e.g., StaleElementReferenceException)
            log.error("Element is not present or not interactable: " + e.getMessage());
            System.err.println("Element is not present or not interactable: " + e.getMessage());

        }
        return false;
    }

    // Method to check if an element is visible, enabled, present, and get its text
    public String isVisibleEnabledPresentAndGetText(WebElement element) {
        try {
            // Wait for the element to be visible
            wait.until(ExpectedConditions.visibilityOf(element));

            // Check if the element is displayed (visible)
            if (element.isDisplayed() && element.isEnabled()) {
                log.info("Element is displayed and enabled. Retrieving text.");
                return element.getText();
            } else {
                return "Element is either not displayed or not enabled.";
            }
        } catch (Exception e) {
            // Handle any exceptions (e.g., StaleElementReferenceException)
            log.error("Error checking element visibility, enablement, or presence: " + e.getMessage());
            System.err.println("Error checking element visibility, enablement, or presence: " + e.getMessage());
            return "Error retrieving text.";
        }
    }

    // Method to check if an element is visible, enabled, present, get its text, and click it
    public String isVisibleEnabledPresentAndGetTextClick(WebElement element) {
        try {
            // Wait for the element to be visible
            wait.until(ExpectedConditions.visibilityOf(element));
            // Check if the element is displayed (visible)
            if (element.isDisplayed() && element.isEnabled()) {
                String text = element.getText();
                element.click(); // Click the element
                System.out.println("Element clicked: " + text);
                log.info("Element clicked: " + text);
                return text; // Return the text of the element
            } else {
                System.out.println("Element is either not displayed or not enabled.");
                return "Element is not displayed or enabled.";
            }
        } catch (Exception e) {
            // Handle any exceptions (e.g., StaleElementReferenceException)
            System.err.println("Error checking element visibility, enablement, or presence: " + e.getMessage());
            return "Error retrieving text.";
        }
    }
}
