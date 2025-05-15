package com.saucedemo.pages;

import com.saucedemo.helperUtilities.assertion.VerificationHelper;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutFinishPage {

    VerificationHelper verificationHelper = new VerificationHelper();

    @FindBy(css = ".complete-header")
    private WebElement completeHeader;

    @FindBy(css = ".complete-text")
    private WebElement completeText;

    @FindBy(className = "pony_express")
    private WebElement ponyExpressImage;

    @FindBy(className = "pony_express")
    private WebElement ponyImage;

    public boolean isCheckoutCompleteTextDisplayed() {
        return verificationHelper.isDisplayed(completeText);
    }

    public String getHeaderText() {
        return verificationHelper.getText(completeHeader);
    }

    public String getCompleteText() {
        return verificationHelper.getText(completeText);
    }

    public boolean isPonyImageDisplayed() {
        return verificationHelper.isDisplayed(ponyExpressImage);
    }

    public String getCompleteHeader() {
        return verificationHelper.getText(completeHeader);

    }

    public boolean isPonyExpressImageDisplayed() {
        return verificationHelper.isDisplayed(ponyExpressImage);

    }

    public String getFinishButtonText() {
        return verificationHelper.getText(completeHeader);

    }

}
