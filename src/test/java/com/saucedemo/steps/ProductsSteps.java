package com.saucedemo.steps;

import com.saucedemo.pages.ProductsPage;
import com.saucedemo.webdriverutilities.WebDrv;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;

public class ProductsSteps {
    private ProductsPage productsPage;


    public ProductsSteps() {
        this.productsPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), ProductsPage.class);
    }

    @Then("I can see {string} displayed")
    public void iCanSeeDisplayed(String header) {
        Assert.assertEquals(header, this.productsPage.getHeaderTxt(), "Header is not matching");
    }

    @Then("I can see product page header {string} displayed")
    public void iCanSeeProductPageHeaderDisplayed(String header) {
        Assert.assertEquals(header, this.productsPage.getHeaderTxt(), "Header is not matching");
    }

    @Then("I should see {int} products displayed")
    public void iShouldSeeProductsAreDisplayed(int expectedCount) {
        Assert.assertEquals(this.productsPage.getProductCount(), expectedCount, "The number of products displayed does not match the expected count.");
    }

    @Then("I should see that the product count is greater than {int}")
    public void iShouldSeeThatTheProductCountIsGreaterThanZero(int counter) {
        Assert.assertTrue(this.productsPage.isProductCountGreaterThanZero() > counter, "The product count is not greater than 0.");
    }

    @Then("I should see a list of products")
    public void iShouldSeeAListOfProducts() {
        Assert.assertTrue(this.productsPage.isProductListDisplayed(), "Product list is not displayed.");
    }

    @Given("I add following products to cart:")
    public void iAddFollowingProductsToCart(DataTable dataTable) {
        List<String> products = dataTable.asList(String.class);
        for (String product : products) {
            this.productsPage.addProductToCart(product);
        }
    }

    @And("I add a product {string} to the cart")
    public void iAddAProductToTheCart(String productTitle) {
        this.productsPage.addProductToCart(productTitle);

    }

    @And("I remove following products from the cart:")
    public void iRemoveFollowingProductsFromTheCart(DataTable dataTable) {
        List<String> products = dataTable.asList(String.class);
        for (String product : products) {
            this.productsPage.removeProductFromTheCart(product);
        }
    }

    @And("I can see {string} button for product {string}")
    public void iCanSeeButtonForProduct(String removeButton, String productName) {
        Assert.assertTrue(this.productsPage.getDisplayedProductNames().contains(productName), "Product with title '" + productName + "' was not found in the list.");
        Assert.assertTrue(this.productsPage.isRemoveButtonDisplayed(removeButton), "Button '" + removeButton + "' was not found for product '" + productName + "'.");

    }

    @Then("I can see products displayed in the page is greater than {string}")
    public void iCanSeeProductsDisplayedIsGreaterThan(String expectedMinimumCountStr) {
        this.productsPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), ProductsPage.class);
        if (this.productsPage == null) {
            throw new IllegalStateException("ProductsPage object is not initialized. Ensure you have successfully navigated to the products page.");
        }
        int expectedMinimumCount = Integer.parseInt(expectedMinimumCountStr);
        int actualProductCount = this.productsPage.getDisplayedProductCount();
        Assert.assertTrue(actualProductCount > expectedMinimumCount,
                "Expected product count to be greater than " + expectedMinimumCount +
                        ", but found " + actualProductCount + " products.");
    }
}