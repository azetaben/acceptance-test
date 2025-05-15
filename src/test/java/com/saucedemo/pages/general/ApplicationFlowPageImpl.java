package com.saucedemo.pages.general;

import com.saucedemo.pages.Page;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.testng.Assert;

public class ApplicationFlowPageImpl extends Page implements ApplicationFlowPage {
    @FindBy(how = How.ID, using = "job_title")
    private WebElement jobTitle;

    @Override
    public void assertElementIsDisplayed(String expectedElementName, boolean isExpectedToBeDisplayed) {
        if (expectedElementName.equalsIgnoreCase("Back Link") && isExpectedToBeDisplayed) {
            Assert.assertTrue(Boolean.parseBoolean(expectedElementName), "");
        }
    }


}
