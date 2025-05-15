package com.saucedemo.factories;

import com.saucedemo.constants.constants.FrameworkConstants;
import com.saucedemo.enums.WaitStrategy;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public final class ExplicitWaitFactory {
    private static final Logger log = LogManager.getLogger(ExplicitWaitFactory.class);
    private static WebDriver driver;

    private ExplicitWaitFactory() {
    }

    public static void setDriver(WebDriver driver) {
        ExplicitWaitFactory.driver = driver;
    }

    public static WebElement performExplicitWait(WaitStrategy waitstrategy, By by) {
        log.info("Performing explicit wait with strategy: " + waitstrategy + " for By: " + by);
        WebElement element = null;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(FrameworkConstants.getExplicitwait()));
        try {
            if (waitstrategy == WaitStrategy.CLICKABLE) {
                element = wait.until(ExpectedConditions.elementToBeClickable(by));
            } else if (waitstrategy == WaitStrategy.PRESENCE) {
                element = wait.until(ExpectedConditions.presenceOfElementLocated(by));
            } else if (waitstrategy == WaitStrategy.HANDLE_STALE_ELEMENT) {
                element = wait.until(d -> {
                    log.info("Searching for the element and handling stale element...");
                    d.navigate().refresh();
                    WebElement refreshedElement = d.findElement(by);
                    log.info("Element found after refresh: " + refreshedElement);
                    return refreshedElement;
                });
            } else if (waitstrategy == WaitStrategy.NONE) {
                element = driver.findElement(by);
            } else if (waitstrategy == WaitStrategy.VISIBLE) {
                element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
            } else if (waitstrategy == WaitStrategy.URL_CONTAINS) {
                wait.until(ExpectedConditions.urlContains("www"));
            } else if (waitstrategy == WaitStrategy.TITLE_CONTAINS) {
                wait.until(ExpectedConditions.titleContains("www"));
            } else if (waitstrategy == WaitStrategy.INVISIBILITY) {
                wait.until(ExpectedConditions.invisibilityOfElementLocated(by));
            }
            log.info("Explicit wait completed successfully. Element: " + element);
        } catch (Exception e) {
            log.error("Explicit wait failed for By: " + by + ". Error: " + e.getMessage());
        }
        return element;
    }

    public static WebElement performExplicitWait(WaitStrategy waitstrategy, WebElement element) {
        log.info("Performing explicit wait with strategy: " + waitstrategy + " for WebElement: " + element);

        WebElement webElement = null;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(FrameworkConstants.getExplicitwait()));
        try {
            if (waitstrategy == WaitStrategy.CLICKABLE) {
                webElement = wait.until(ExpectedConditions.elementToBeClickable(element));
            } else if (waitstrategy == WaitStrategy.PRESENCE) {
                webElement = wait.until(ExpectedConditions.visibilityOf(element));
            } else if (waitstrategy == WaitStrategy.VISIBLE) {
                webElement = wait.until(ExpectedConditions.visibilityOf(element));
            } else if (waitstrategy == WaitStrategy.NONE) {
                webElement = element;
            } else if (waitstrategy == WaitStrategy.ELEMENT_TO_BE_ENABLED) {
                webElement = wait.until(ExpectedConditions.elementToBeClickable(element));
            } else if (waitstrategy == WaitStrategy.ELEMENT_TO_BE_INVISIBLE) {
                wait.until(ExpectedConditions.invisibilityOf(element));
            }
            log.info("Explicit wait completed successfully. WebElement: " + webElement);
        } catch (Exception e) {
        }
        return webElement;
    }

    public static List<WebElement> performExplicitWait(WaitStrategy waitstrategy, List<WebElement> elements) {
        log.info("Performing explicit wait with strategy: " + waitstrategy + " for List<WebElement>.");
        List<WebElement> webElements = null;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(FrameworkConstants.getExplicitwait()));
        try {
            if (waitstrategy == WaitStrategy.PRESENCE) {
                webElements = wait.until(ExpectedConditions.visibilityOfAllElements(elements));
            } else if (waitstrategy == WaitStrategy.VISIBLE) {
                webElements = wait.until(ExpectedConditions.visibilityOfAllElements(elements));
            } else if (waitstrategy == WaitStrategy.NONE) {
                webElements = elements;
            } else if (waitstrategy == WaitStrategy.VISIBILITY_OF_ALL_ELEMENTS) {
                webElements = wait.until(ExpectedConditions.visibilityOfAllElements(elements));
            }
            log.info("Explicit wait completed successfully for List<WebElement>. Size: " + (webElements != null ? webElements.size() : "null"));
        } catch (Exception e) {
            log.error("Explicit wait failed for List<WebElement>. Error: " + e.getMessage());
        }
        return webElements;
    }
}
