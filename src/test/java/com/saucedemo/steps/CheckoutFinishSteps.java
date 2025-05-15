package com.saucedemo.steps;

import com.saucedemo.pages.CheckoutFinishPage;
import com.saucedemo.webdriverutilities.WebDrv;
import io.cucumber.java.en.Then;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CheckoutFinishSteps {

    private CheckoutFinishPage checkoutFinishPage;

    public CheckoutFinishSteps() {
        this.checkoutFinishPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), CheckoutFinishPage.class);
    }

    @Then("I should see the header {string}")
    public void iShouldSeeTheHeader(String expectedHeader) {
        String actualHeader = this.checkoutFinishPage.getCompleteHeader();
        Assert.assertEquals(actualHeader, expectedHeader, "Header does not match!");
    }

    @Then("I should see the message containing {string}")
    public void iShouldSeeTheMessageContaining(String expectedMessage) {
        String actualText = this.checkoutFinishPage.getCompleteText();
        Assert.assertTrue(actualText.contains(expectedMessage), "Completion message does not match!");
    }

    @Then("I should see the pony express image")
    public void iShouldSeeThePonyExpressImage() {
        Assert.assertTrue(this.checkoutFinishPage.isPonyExpressImageDisplayed(), "Pony express image is not displayed!");
    }

    @Then("I verify that the checkout complete page is displayed")
    public void verifyCheckoutCompletePageIsDisplayed() {
        Assert.assertTrue(this.checkoutFinishPage.isCheckoutCompleteTextDisplayed(), "Checkout complete page is not visible.");
    }

    @Then("I verify the heading text is {string}")
    public void verifyHeadingText(String expectedHeader) {
        Assert.assertEquals(this.checkoutFinishPage.getHeaderText(), expectedHeader, "Header text does not match.");
    }

    @Then("I verify {string}")
    public void verifyCompleteText(String expectedText) {
        Assert.assertTrue(this.checkoutFinishPage.getCompleteText().contains(expectedText), "Complete text does not match.");
    }

    @Then("I verify that the pony image is displayed")
    public void verifyPonyImageIsDisplayed() {
        Assert.assertTrue(this.checkoutFinishPage.isPonyImageDisplayed(), "Pony image is not visible.");
    }


}
