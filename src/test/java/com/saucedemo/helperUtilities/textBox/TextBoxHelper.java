/**
 * @author rahul.rathore
 * <p>07-Aug-2016
 */
package com.saucedemo.helperUtilities.textBox;

import com.saucedemo.helperUtilities.generic.GenericHelper;
import com.saucedemo.helperUtilities.logger.LoggerHelper;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TextBoxHelper extends GenericHelper {

    private final Logger log = LoggerHelper.getLogger(TextBoxHelper.class);
    private WebDriver driver;

    public TextBoxHelper() {
        super();
        log.debug("TextBoxHelper : " + this.driver.hashCode());
    }

    public void sendKeys(By locator, String value) {
        log.info("Locator : " + locator + " Value : " + value);
        getElement(locator).sendKeys(value);
    }

    public void clear(By locator) {
        log.info("Locator : " + locator);
        getElement(locator).clear();
    }

    public String getText(By locator) {
        log.info("Locator : " + locator);
        return getElement(locator).getText();
    }

    public void clearAndSendKeys(By locator, String value) {
        WebElement element = getElement(locator);
        element.clear();
        element.sendKeys(value);
        log.info("Locator : " + locator + " Value : " + value);
    }
}
