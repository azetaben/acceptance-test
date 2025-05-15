package com.saucedemo.steps;

import com.saucedemo.pages.CheckoutFinishPage;
import com.saucedemo.pages.CheckoutOverviewPage;
import com.saucedemo.pages.CheckoutYourInformationPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.webdriverutilities.WebDrv;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CheckoutYourInformationAndSummarySteps {
    private CheckoutOverviewPage checkoutOverviewPage;
    private CheckoutYourInformationPage checkoutYourInformationPage;
    private CheckoutFinishPage checkoutFinishPage;
    private ProductsPage productsPage;

    public CheckoutYourInformationAndSummarySteps() {
        this.checkoutYourInformationPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), CheckoutYourInformationPage.class);
        this.checkoutOverviewPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), CheckoutOverviewPage.class);
        this.checkoutFinishPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), CheckoutFinishPage.class);
        this.productsPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), ProductsPage.class);
    }

    @When("I enter the first name {string}")
    public void iEnterTheFirstName(String firstName) {
        this.checkoutYourInformationPage.enterFirstName(firstName);
    }

    @When("I enter the last name {string}")
    public void iEnterTheLastName(String lastName) {
        this.checkoutYourInformationPage.enterLastName(lastName);
    }

    @When("I enter the postal code {string}")
    public void iEnterThePostalCode(String postalCode) {
        this.checkoutYourInformationPage.enterPostalCode(postalCode);
    }

    @When("I click the continue button")
    public void iClickTheContinueButton() {
        this.checkoutOverviewPage = this.checkoutYourInformationPage.clickContinueButton();
    }

    @When("I click on the {string} button")
    public void iClickOnTheContinueButton(String continueButtonName) {
        if (continueButtonName.equals("CONTINUE")) {
            this.checkoutYourInformationPage.clickContinueButton();
        }
    }

    @Then("I should be taken to the next step in the checkout process")
    public void iShouldBeTakenToTheNextStepInTheCheckoutProcess() {
        String currentUrl = WebDrv.getInstance().getWebDriver().getCurrentUrl();
        assert currentUrl != null;
        Assert.assertTrue(currentUrl.contains("checkout-step-two.html"), "User is not taken to the next step in the checkout process.");
    }

    @When("I check the quantity of {string}")
    public void iCheckTheQuantityOf(String productName) {
        String actualQuantity = this.checkoutOverviewPage.getItemQuantityByName(productName);
        Assert.assertEquals(actualQuantity, "1", "Quantity does not match!");
    }

    @Then("I verify that all elements are present and visible")
    public void isElementVisibleEnabledAndPresent() {
        Assert.assertTrue(this.checkoutYourInformationPage.isFirstNameInputDisplayedEnabledAndPresent(), "First name input is not visible or enabled");
        Assert.assertTrue(this.checkoutYourInformationPage.isLastNameInputDisplayedEnabledAndPresent(), "Last name input is not visible or enabled");
        Assert.assertTrue(this.checkoutYourInformationPage.isPostalOrZipCodeInputDisplayedEnabledAndPresent(), "Postal code input is not visible or enabled");
        Assert.assertTrue(this.checkoutYourInformationPage.isCancelButtonDisplayedEnabledAndPresent(), "Cancel button is not visible or enabled");
        Assert.assertTrue(this.checkoutYourInformationPage.isContinueButtonDisplayedEnabledAndPresent(), "Continue button is not visible or enabled");
    }

    @When("I check the price of {string}")
    public void iCheckThePriceOf(String productName) {
        String actualPrice = this.checkoutOverviewPage.getItemPriceByName(productName);
        Assert.assertEquals(actualPrice, "$29.99", "Price does not match!");
    }

    @When("I check the total amount")
    public void iCheckTheTotalAmount() {
        String actualTotal = this.checkoutOverviewPage.getTotalAmount();
        Assert.assertEquals(actualTotal, "$43.18", "Total amount does not match!");
    }

    @When("I click the finish button")
    public void iClickTheFinishButton() {
        this.checkoutOverviewPage.clickFinishButton();

    }

    @When("I tap on the {string} button")
    public void iTapOnTheButton(String finishButtonText) {
        Assert.assertTrue(this.checkoutOverviewPage.getFinishButtonText().contains(finishButtonText), "Finish button text does not match.");
        this.checkoutOverviewPage.clickFinishButton();
    }


    @When("I enter first name {string}, last name {string}, and zip code {string}")
    public void iEnterFirstNameLastNameAndPostalCode(String firstName, String lastName, String zipCode) {
        this.checkoutYourInformationPage.enterFirstName(firstName);
        this.checkoutYourInformationPage.enterLastName(lastName);
        this.checkoutYourInformationPage.enterPostalCode(zipCode);
    }


    @When("I enter first name {string} last name {string} and zip code {string}")
    public void iEnterFirstNameLastNameAndZipCode(String firstName, String lastName, String zipCode) {
        this.checkoutYourInformationPage.enterFirstName(firstName);
        this.checkoutYourInformationPage.enterLastName(lastName);
        this.checkoutYourInformationPage.enterPostalCode(zipCode);
    }

    @And("I should see first name field, last name field, zip code field and {string} button are present, displayed and enabled")
    public void iShouldSeeFirstNameAndLastArePresentDisplayedAndEnabled(String cancelButtonText) {
        Assert.assertTrue(this.checkoutYourInformationPage.isFirstNameInputDisplayedEnabledAndPresent(), "First name input is not displayed, present or enabled.");
        Assert.assertTrue(this.checkoutYourInformationPage.isLastNameInputDisplayedEnabledAndPresent(), "Last name input is not displayed, present or enabled.");
        Assert.assertTrue(this.checkoutYourInformationPage.isPostalOrZipCodeInputDisplayedEnabledAndPresent(), "Postal code input is not displayed, present or enabled.");
        Assert.assertTrue(this.checkoutYourInformationPage.isCancelButtonDisplayedEnabledAndPresent(), "Cancel button is not displayed, present or enabled.");
        Assert.assertTrue(this.checkoutYourInformationPage.isContinueButtonDisplayedEnabledAndPresent(), "Continue button is not displayed, present or enabled.");
        Assert.assertEquals(this.checkoutYourInformationPage.getCancelButtonText(), cancelButtonText, "Cancel button text does not match.");

    }

    @Then("I should see an {string} displayed")
    public void iShouldSeeAnErrorWaringMessageDisplayed(String errorMessage) {
        Assert.assertTrue(this.checkoutYourInformationPage.isErrorWarningRedMessageDisplayed(), "Error message is not displayed.");
        Assert.assertTrue(this.checkoutYourInformationPage.getErrorWarningRedMessageTest().contains(errorMessage), "Error message does not match!");
    }

    @Then("I verify that the Checkout Overview heading is displayed")
    public void verifyCheckoutSummaryIsDisplayed() {
        Assert.assertTrue(this.checkoutOverviewPage.isCheckoutSummaryVisibleDisplayed(), "Checkout summary is not visible.");
    }

    @Then("I verify the item names, quantities, and prices")
    public void verifyItemDetails() {
        Assert.assertTrue(this.checkoutOverviewPage.areItemNamesDisplayed(), "Item names are not displayed");
        Assert.assertTrue(this.checkoutOverviewPage.areItemQuantitiesDisplayed(), "Item quantities are not displayed");
        Assert.assertTrue(this.checkoutOverviewPage.areItemPricesDisplayed(), "Item prices are not displayed");
    }

    @Then("I verify the subtotal, tax, and total")
    public void verifyTotals() {
        Assert.assertTrue(this.checkoutOverviewPage.getSubtotalText().contains("$"), "Subtotal does not match.");
        Assert.assertTrue(this.checkoutOverviewPage.getTaxText().contains("$"), "Tax does not match.");
        Assert.assertTrue(this.checkoutOverviewPage.getTotalText().contains("$"), "Total does not match.");
    }

    @When("I click on the finish button")
    public void clickFinishButton() {
        this.checkoutFinishPage = this.checkoutOverviewPage.clickFinishButton();
    }

    @When("I click on the cancel button")
    public void clickCancelButton() {
        this.productsPage = this.checkoutOverviewPage.clickCancelButton();
    }

    @When("I click {string} button")
    public void iClickOnTheCancelButton(String cancelButtonText) {
        Assert.assertTrue(this.checkoutOverviewPage.getCancelButtonText().contains(cancelButtonText), "Cancel button text does not match.");
        this.productsPage = this.checkoutOverviewPage.clickCancelButton();
    }

    @And("I can see the {string} button")
    public void iCanSeeTheCancelButton(String cancelButtonText) {
        Assert.assertTrue(this.checkoutOverviewPage.getCancelButtonText().contains(cancelButtonText), "Cancel button does not match.");

    }

    @Then("I verify the Payment Information as {string}")
    public void iVerifyThePaymentInformationAs(String paymentInformation) {
        Assert.assertTrue(this.checkoutOverviewPage.getSauceCardText().contains(paymentInformation), "Payment information does not match.");

    }

    @Then("I verify the Shipping Information as {string}")
    public void iVerifyTheShippingInformationAs(String shippingInformation) {
        Assert.assertTrue(this.checkoutOverviewPage.getFreePonyExpressText().contains(shippingInformation), "Shipping information does not match.");

    }

}
