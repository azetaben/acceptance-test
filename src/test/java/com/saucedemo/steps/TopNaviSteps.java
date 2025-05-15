package com.saucedemo.steps;

import com.saucedemo.pages.*;
import com.saucedemo.utils.PageElementChecker;
import com.saucedemo.webdriverutilities.WebDrv;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class TopNaviSteps {
    private TopNaviLinksPage topNaviLinksPage;
    private LoginPage loginPage;
    private ProductsPage productsPage;
    private PageElementChecker pageElementChecker;
    private CartPage cartPage;
    private Page page;
    private TogglePage togglePage;

    public TopNaviSteps() {
        this.topNaviLinksPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), TopNaviLinksPage.class);
        this.loginPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), LoginPage.class);
        this.productsPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), ProductsPage.class);
        this.cartPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), CartPage.class);
        this.pageElementChecker = new PageElementChecker(WebDrv.getInstance().getWebDriver());
        this.page = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), Page.class);
        this.togglePage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), TogglePage.class);
    }


    @And("I tap on the toggle button")
    public void iTapOnTopLeftMenuIcon() {
        this.togglePage = this.topNaviLinksPage.clickMenuIcon();
    }

    @And("I can see {string} items in the cart")
    public void iCanSeeItemsInTheCart(String itemsCount) {
        Assert.assertTrue(this.topNaviLinksPage.getShoppingCartCounterText().contains(itemsCount), "Shopping Cart is not displayed");
    }

    @And("I tap on {string} link")
    public void iTapOnLink(String cartLink) {
        this.cartPage = this.topNaviLinksPage.clickCartIcon();
    }

    @Then("Cart should be empty")
    public void cartIsEmpty() {
        this.topNaviLinksPage.verifyCartIsEmpty();
    }

    @Then("cart should be empty {string}")
    public void cart_should_be_empty(String arg0) {
        this.topNaviLinksPage.verifyCartIsEmpty();
        this.topNaviLinksPage.verifyTheCartIsEmpty(arg0);

    }

}
