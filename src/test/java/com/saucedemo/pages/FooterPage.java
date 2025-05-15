package com.saucedemo.pages;

import com.saucedemo.helperUtilities.javaScript.ScrollPageHelper;
import com.saucedemo.webdriverutilities.WebDrv;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class FooterPage {
    private static final Logger log = LogManager.getLogger(CheckoutOverviewPage.class);


    public List<String> getSocialMediaLinks() throws Exception {
        log.info("Getting social media links");
        new ScrollPageHelper().scrollToBottomOfThePage();
        List<WebElement> socialMediaElements = WebDrv.getInstance().getWebDriver().findElements(By.cssSelector(".social li"));
        return socialMediaElements.stream().map(WebElement::getText).toList();
    }

    public String getCopyrightInfo() {
        WebElement copyrightElement = WebDrv.getInstance().getWebDriver().findElement(By.cssSelector(".footer_copy"));
        return copyrightElement.getText();
    }

    public String getFooterRobotImageSrc() {
        WebElement robotImage = WebDrv.getInstance().getWebDriver().findElement(By.cssSelector(".footer_robot"));
        return robotImage.getDomAttribute("src");
    }


}

