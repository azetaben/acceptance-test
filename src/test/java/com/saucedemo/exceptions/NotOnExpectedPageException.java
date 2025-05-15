package com.saucedemo.exceptions;

import com.saucedemo.helperUtilities.pageException.PageException;
import org.openqa.selenium.WebDriver;

import java.util.Objects;

public class NotOnExpectedPageException extends Exception {
    private static WebDriver driver;

    public NotOnExpectedPageException(String message) {
        super(message);
    }

    public static void checkIfOnTheCorrectPageOtherwiseThrowException(String pageUrl, String exceptionMessage) throws NotOnExpectedPageException, PageException {
        if (!isCurrentPageTheExpectedPage(pageUrl)) {
            throw new NotOnExpectedPageException(exceptionMessage);
        }
    }

    private static boolean isCurrentPageTheExpectedPage(String pageUrl) throws PageException {
        return Objects.equals(driver.getCurrentUrl(), pageUrl);
    }
}
