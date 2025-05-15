package com.saucedemo.pages;

import com.google.common.util.concurrent.Uninterruptibles;
import com.saucedemo.helperUtilities.assertion.VerificationHelper;
import com.saucedemo.helperUtilities.globalVar.GlobalVarsHelper;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class TogglePage {
    private static final Logger log = LogManager.getLogger(CheckoutOverviewPage.class);
    VerificationHelper verificationHelper = new VerificationHelper();

    @FindBy(css = ".bm-cross-button")
    private WebElement crossButton;

    @FindBy(css = "a.bm-item.menu-item")
    private List<WebElement> menuItems;

    public boolean isReactCloseMenuIconDisplayedAndEnabled() {
        return verificationHelper.isDisplayedAndEnabled(crossButton);
    }

    public TopNaviLinksPage clickCrossButton() {
        if (isReactCloseMenuIconDisplayedAndEnabled()) {
            crossButton.click();
            Uninterruptibles.sleepUninterruptibly(Duration.ofSeconds(GlobalVarsHelper.TWO));
            log.info("Clicked on close button");
        } else {
            log.error("Close button is not displayed or enabled");
        }
        return new TopNaviLinksPage();
    }

    public ProductsPage clickOnTopLeftMenuItem(String itemName) {
        menuItems.stream().parallel().filter(webElement -> webElement.getText().contains(itemName)).findFirst().ifPresent(WebElement::click);
        log.info("Clicked on the toggle item : " + itemName);
        return new ProductsPage();
    }

    public String getTopLeftMenuItems() {
        log.info("Getting toggle menu items");
        return menuItems.stream().parallel().map(WebElement::getText).collect(Collectors.joining("\n"));

    }

}
