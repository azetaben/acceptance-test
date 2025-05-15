package com.saucedemo.pages;

import com.google.common.util.concurrent.Uninterruptibles;
import com.saucedemo.helperUtilities.assertion.VerificationHelper;
import com.saucedemo.helperUtilities.elements.ElementHelper;
import com.saucedemo.helperUtilities.globalVar.GlobalVarsHelper;
import com.saucedemo.webdriverutilities.WebDrv;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

public class TopNaviLinksPage {
    private static final Logger log = LogManager.getLogger(CheckoutOverviewPage.class);
    VerificationHelper verificationHelper = new VerificationHelper();
    ElementHelper elementHelper = new ElementHelper(WebDrv.getInstance().getWebDriver(), Duration.ofSeconds(GlobalVarsHelper.getDefaultExplicitTimeout()));

    @FindBy(css = ".fa-layers-counter.shopping_cart_badge")
    private WebElement shoppingCartCounterBadge;

    @FindBy(css = "span.fa-layers-counter.shopping_cart_badge")
    private List<WebElement> shoppingCartCounterBadgesList;

    @FindBy(css = "svg[role='img']")
    private WebElement cartIcon;

    @FindBy(css = ".peek")
    private WebElement logoPeekIcon;

    @FindBy(css = "div[class='bm-burger-button'] button")
    private WebElement toggleButton;

    public WebElement getLogoPeekIcon() {
        return logoPeekIcon;

    }

    public boolean isMenuIconDisplayed() {
        return verificationHelper.isDisplayed(toggleButton);

    }

    public TogglePage clickMenuIcon() {
        toggleButton.click();
        Uninterruptibles.sleepUninterruptibly(Duration.ofSeconds(GlobalVarsHelper.ONE));
        log.info("Clicked on the toggle button");
        return new TogglePage();
    }

    public String getShoppingCartCounterText() {
        Uninterruptibles.sleepUninterruptibly(Duration.ofSeconds(GlobalVarsHelper.ONE)); // Consider explicit waits
        try {
            // Use the @FindBy element
            return verificationHelper.getText(shoppingCartCounterBadge);
        } catch (NoSuchElementException e) {
            log.warn("Shopping cart counter badge element not found when trying to get text. Assuming cart is empty.");
            return "";
        }
    }

    public boolean isShoppingCartCounterBadgeDisplayed() {
        try {
            return verificationHelper.isDisplayed(shoppingCartCounterBadge);
        } catch (NoSuchElementException e) {
            log.info("Shopping cart counter badge element not found (isDisplayed check), thus not displayed.");
            return false;
        }
    }

    public boolean isCartIconDisplayed() {
        return verificationHelper.isDisplayed(cartIcon);
    }

    public CartPage clickCartIcon() {
        cartIcon.click();
        log.info("Clicked cart icon");
        return new CartPage();
    }

    public void verifyCartIsEmpty() {
        Assert.assertTrue(shoppingCartCounterBadgesList.isEmpty(),
                "Expected no cart counter badge to be found (list should be empty), but " + shoppingCartCounterBadgesList.size() + " were found.");
        log.info("Successfully verified that the cart is empty (no counter badge found in DOM via list check).");
    }

    public void verifyCartIsEmptyByExpectingNoSuchElement() {
        boolean wasBadgeFoundAndDisplayed = false;
        try {
            if (shoppingCartCounterBadge.isDisplayed()) {
                wasBadgeFoundAndDisplayed = true; // Element found and displayed
                log.info("Cart counter badge was found and is displayed, which indicates a non-empty cart or UI error.");
            } else {
                log.info("Cart counter badge was found BUT IS NOT DISPLAYED. Treating as potentially empty or hidden.");
            }
        } catch (org.openqa.selenium.NoSuchElementException e) {
            log.info("Cart counter badge not found (NoSuchElementException), which is consistent with an empty cart.");
            wasBadgeFoundAndDisplayed = false;
        }

        Assert.assertFalse(wasBadgeFoundAndDisplayed,
                "Cart should be empty (counter badge should not be found or not be displayed), but it was found and displayed.");
        log.info("Successfully verified that the cart is empty (counter badge not found/displayed, as expected).");
    }

    public void verifyTheCartIsEmpty(String number) {
        verifyCartIsEmpty();
        log.info("Verified that the cart badge is absent.");
        Assert.assertEquals(number, "0", "External number check: Expected cart to be represented as '0'.");
    }
}

