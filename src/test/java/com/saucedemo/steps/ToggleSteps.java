package com.saucedemo.steps;

import com.saucedemo.pages.ProductsPage;
import com.saucedemo.pages.TogglePage;
import com.saucedemo.pages.TopNaviLinksPage;
import com.saucedemo.webdriverutilities.WebDrv;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ToggleSteps {

    private final TogglePage togglePage;
    private TopNaviLinksPage topNaviLinksPage;
    private ProductsPage productsPage;


    public ToggleSteps() {
        this.topNaviLinksPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), TopNaviLinksPage.class);
        this.togglePage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), TogglePage.class);
        this.productsPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), ProductsPage.class);
    }


    @And("I click on the logout link")
    public void iClickOnTheLogoutLink() {
        this.togglePage.clickOnTopLeftMenuItem("Logout");
    }

    @And("I click on the {string} link")
    public void iClickOnTheLink(String itemName) {
        this.productsPage = this.togglePage.clickOnTopLeftMenuItem(itemName);
    }

    @And("I should see the following links:")
    public void iShouldSeeTheFollowingLinks(DataTable dataTable) {
        Assert.assertTrue(this.togglePage.getTopLeftMenuItems().contains(dataTable.cell(0, 0)));
        Assert.assertTrue(this.togglePage.getTopLeftMenuItems().contains(dataTable.cell(1, 0)));
        Assert.assertTrue(this.togglePage.getTopLeftMenuItems().contains(dataTable.cell(2, 0)));
        Assert.assertTrue(this.togglePage.getTopLeftMenuItems().contains(dataTable.cell(3, 0)));

    }

    @And("I tap on the cross X button")
    public void iCloseTheLeftMenuIcon() {
        this.topNaviLinksPage = this.togglePage.clickCrossButton();
    }

}
