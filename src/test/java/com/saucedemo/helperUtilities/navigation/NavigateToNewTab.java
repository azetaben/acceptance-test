package com.saucedemo.helperUtilities.navigation;

import com.google.common.util.concurrent.Uninterruptibles;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class NavigateToNewTab {
    private static final Logger log = LogManager.getLogger(NavigateToNewTab.class);
    private static WebDriver driver;

    public static void setDriver(WebDriver driver) {
        NavigateToNewTab.driver = driver;
    }

    public static void navigateToNewTab() throws Exception {
        log.info("Navigating to a new tab.");
        String parent = driver.getWindowHandle();
        Set<String> s1 = driver.getWindowHandles();
        for (String child_window : s1) {
            if (!parent.equals(child_window)) {
                log.info("Switching to child window: " + child_window);
                Thread.sleep(500);
                driver.switchTo().window(child_window);
                log.info("Switched to child window: " + child_window);
            }
        }
        log.info("Navigated to new tab successfully.");
    }

    public static void closeChildWindow() throws Exception {
        log.info("Closing child window.");
        String parent = driver.getWindowHandle();
        Set<String> s1 = driver.getWindowHandles();
        Iterator<String> I1 = s1.iterator();
        while (I1.hasNext()) {
            String child_window = I1.next();
            if (!parent.equals(child_window)) {
                log.info("Switching to child window: " + child_window + " and closing it.");
                Uninterruptibles.sleepUninterruptibly(Duration.ofMillis(500));
                driver.switchTo().window(child_window).close();
                log.info("Closed child window: " + child_window);
            }
        }
        log.info("Switching back to parent window: " + parent);
        driver.switchTo().window(parent);
        log.info("Switched back to parent window: " + parent);
        log.info("Child window closed successfully.");
    }
}
