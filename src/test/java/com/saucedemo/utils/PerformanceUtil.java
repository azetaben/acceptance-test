package com.saucedemo.utils;

import org.openqa.selenium.WebDriver;

public class PerformanceUtil {

    public static long measurePageLoadTime(WebDriver driver, String url) {
        long startTime = System.currentTimeMillis();
        driver.get(url);
        long endTime = System.currentTimeMillis();
        return endTime - startTime;
    }
}
