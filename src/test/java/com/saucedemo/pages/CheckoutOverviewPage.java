package com.saucedemo.pages;

import com.saucedemo.helperUtilities.assertion.VerificationHelper;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CheckoutOverviewPage {
    private static final Logger log = LogManager.getLogger(CheckoutOverviewPage.class);
    VerificationHelper verificationHelper = new VerificationHelper();

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(className = "summary_info_label")
    private List<WebElement> summaryInfoLabels;

    @FindBy(css = "div[class='summary_info'] div:nth-child(2)")
    private WebElement sauceCardLabel;

    @FindBy(css = "div[class='summary_info'] div:nth-child(4)")
    private WebElement freePonyExpressLabel;

    @FindBy(className = "cart_list")
    private WebElement cartList;

    @FindBy(className = "summary_quantity")
    private List<WebElement> itemQuantities;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> itemNames;

    @FindBy(className = "inventory_item_price")
    private List<WebElement> itemPrices;

    @FindBy(className = "summary_subtotal_label")
    private WebElement subtotalLabel;

    @FindBy(className = "summary_tax_label")
    private WebElement taxLabel;

    @FindBy(className = "summary_total_label")
    private WebElement totalLabel;

    @FindBy(className = "cart_cancel_link")
    private WebElement cancelButton;

    @FindBy(className = "btn_action")
    private WebElement finishButton;


    public boolean isCheckoutSummaryVisibleDisplayed() {
        return verificationHelper.isDisplayed(cartList);
    }

    public String getSauceCardText() {
        return verificationHelper.getText(sauceCardLabel);
    }

    public String getFreePonyExpressText() {
        return verificationHelper.getText(freePonyExpressLabel);
    }

    public boolean isSauceCardDisplayed() {
        return verificationHelper.isDisplayed(sauceCardLabel);
    }

    public boolean isFreePonyExpressDisplayed() {
        return verificationHelper.isDisplayed(freePonyExpressLabel);
    }

    public List<String> getItemNames() {
        log.info("Getting item names");
        return itemNames.stream().map(WebElement::getText).toList();
    }

    public boolean areItemNamesDisplayed() {
        log.info("Getting item names");
        return verificationHelper.areElementsDisplayed(itemNames);
    }

    public List<String> getItemQuantities() {
        return itemQuantities.stream().map(WebElement::getText).toList();
    }

    public boolean areItemQuantitiesDisplayed() {
        return verificationHelper.areElementsDisplayed(itemQuantities);
    }

    public List<String> getItemPrices() {
        log.info("Getting item prices");
        return itemPrices.stream().map(WebElement::getText).toList();
    }

    public boolean areItemPricesDisplayed() {
        log.info("Getting items prices...");
        return verificationHelper.areElementsDisplayed(itemPrices);
    }

    public String getSubtotalText() {
        return verificationHelper.getText(subtotalLabel);
    }

    public boolean isSubtotalDisplayed() {
        return verificationHelper.isElementPresent(subtotalLabel);
    }

    public String getTaxText() {
        return verificationHelper.getText(taxLabel);
    }

    public boolean isTaxDisplayed() {
        return verificationHelper.isElementPresent(taxLabel);
    }

    public String getTotalText() {
        return verificationHelper.getText(totalLabel);
    }

    public boolean isTotalDisplayed() {
        return verificationHelper.isElementPresent(totalLabel);
    }

    public CheckoutFinishPage clickFinishButton() {
        finishButton.click();
        log.info("Clicked on Finish button");
        return new CheckoutFinishPage();
    }

    public ProductsPage clickCancelButton() {
        cancelButton.click();
        log.info("Clicked on Cancel button");
        return new ProductsPage();
    }

    public String getItemQuantityByName(String productName) {
        for (WebElement item : cartItems) {
            String itemName = item.findElement(By.className("inventory_item_name")).getText();
            if (itemName.equals(productName)) {
                return item.findElement(By.className("summary_quantity")).getText();
            }
        }
        return "0";
    }

    public String getItemPriceByName(String productName) {
        for (WebElement item : cartItems) {
            String itemName = item.findElement(By.className("inventory_item_name")).getText();
            if (itemName.equals(productName)) {
                return item.findElement(By.className("inventory_item_price")).getText();
            }
        }
        return "$0.00";
    }

    public String getTotalAmount() {
        for (WebElement label : summaryInfoLabels) {
            if (label.getText().equals("Total:")) {
                return label.findElement(By.xpath("following-sibling::div")).getText();
            }
        }
        return "$0.00";
    }

    public String getFinishButtonText() {
        return verificationHelper.getText(finishButton);

    }

    public boolean isFinishButtonDisplayed() {
        return verificationHelper.isDisplayed(finishButton);
    }

    public String getCancelButtonText() {
        return verificationHelper.getText(cancelButton);
    }

    public boolean isCancelButtonDisplayed() {
        return verificationHelper.isDisplayed(cancelButton);
    }
}
