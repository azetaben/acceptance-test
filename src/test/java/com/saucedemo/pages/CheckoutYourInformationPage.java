package com.saucedemo.pages;

import com.saucedemo.helperUtilities.assertion.VerificationHelper;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutYourInformationPage {
    private static final Logger log = LogManager.getLogger(CheckoutOverviewPage.class);
    VerificationHelper verificationHelper = new VerificationHelper();

    @FindBy(id = "first-name")
    private WebElement firstNameInput;

    @FindBy(id = "last-name")
    private WebElement lastNameInput;

    @FindBy(id = "postal-code")
    private WebElement postalOrZipCodeInput;

    @FindBy(css = ".cart_cancel_link")
    private WebElement cancelButton;

    @FindBy(className = "cart_button")
    private WebElement continueButton;

    @FindBy(css = "h3[data-test='error']")
    private WebElement errorWarningRedMessage;

    public void enterFirstName(String firstName) {
        firstNameInput.clear();
        firstNameInput.sendKeys(firstName);
        log.info("Entered first name");
    }

    public void enterLastName(String lastName) {
        lastNameInput.clear();
        lastNameInput.sendKeys(lastName);
        log.info("Entered last name");
    }

    public void enterPostalCode(String postalCode) {
        postalOrZipCodeInput.clear();
        postalOrZipCodeInput.sendKeys(postalCode);
        log.info("Entered postal code");
    }

    public CartPage clickCancelButton() {
        cancelButton.click();
        log.info("Clicked on the Cancel button");
        return new CartPage();
    }

    public CheckoutOverviewPage clickContinueButton() {
        continueButton.click();
        log.info("Clicked on the Continue button");
        return new CheckoutOverviewPage();
    }

    public void clickOnContinueButton() {
        continueButton.click();
        log.info("Clicked on the Continue button");
    }

    public String getCancelButtonText() {
        return verificationHelper.getText(cancelButton);
    }

    public String getContinueButtonText() {
        return verificationHelper.getText(continueButton);
    }

    public String getErrorWarningRedMessageTest() {
        return verificationHelper.getText(errorWarningRedMessage);
    }

    public boolean isErrorWarningRedMessageDisplayed() {
        return verificationHelper.isDisplayed(errorWarningRedMessage);
    }

    public boolean isFirstNameInputDisplayedEnabledAndPresent() {
        return verificationHelper.isDisplayedAndEnabled(firstNameInput) && verificationHelper.isElementPresent(firstNameInput);
    }

    public boolean isLastNameInputDisplayedEnabledAndPresent() {
        return verificationHelper.isDisplayedAndEnabled(lastNameInput) && verificationHelper.isElementPresent(lastNameInput);
    }

    public boolean isPostalOrZipCodeInputDisplayedEnabledAndPresent() {
        return verificationHelper.isDisplayedAndEnabled(postalOrZipCodeInput) && verificationHelper.isElementPresent(postalOrZipCodeInput);
    }

    public boolean isCancelButtonDisplayedEnabledAndPresent() {
        return verificationHelper.isDisplayedAndEnabled(cancelButton) && verificationHelper.isElementPresent(cancelButton);
    }

    public boolean isContinueButtonDisplayedEnabledAndPresent() {
        return verificationHelper.isDisplayedAndEnabled(continueButton) && verificationHelper.isElementPresent(continueButton);
    }


}
