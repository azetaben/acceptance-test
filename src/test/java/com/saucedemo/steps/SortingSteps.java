package com.saucedemo.steps;

import com.saucedemo.pages.ProductSorter;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.webdriverutilities.WebDrv;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class SortingSteps {
    private final ProductSorter productSorter;
    private final ProductsPage productsPage;

    public SortingSteps() {
        this.productSorter = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), ProductSorter.class);
        this.productsPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), ProductsPage.class);

    }

    @When("I select price option {string} from the sort drop down list")
    public void selectPriceOption(String sortOption) {
        this.productSorter.sortProducts(sortOption);
    }

    @When("I select {string} from the sort drop down list")
    public void selectSortOption(String sortOption) {
        this.productSorter.sortProducts(sortOption);
    }

    @Then("I can see {string} is selected by default")
    public void verifyDefaultSortOption(String expectedSortOption) {
        Select sortSelect = new Select(WebDrv.getInstance().getWebDriver().findElement(By.className("product_sort_container")));
        Assert.assertEquals(sortSelect.getFirstSelectedOption().getText(), expectedSortOption, "Default sort option is not as expected.");
    }

    @Then("I should see sorted result for {string}")
    public void i_should_see_sorted_result_for(String sortOption) {
        switch (sortOption) {
            case "Name (A to Z)":
                Assert.assertTrue(this.productsPage.areProductNamesSortedAtoZ());
                break;
            case "Name (Z to A)":
                Assert.assertTrue(this.productsPage.areProductNamesSortedZtoA());
                break;
            case "Price (high to low)":
                Assert.assertTrue(this.productsPage.arePricesSortedHighToLow());
                break;
            case "Price (low to high)":
                Assert.assertTrue(this.productsPage.arePricesSortedLowToHigh());
                break;
            default:
                throw new IllegalArgumentException("Invalid sort option: " + sortOption);
        }
        System.out.println("Sorted by: " + sortOption);
    }

    @Then("I should see sorted result for {string} not matching option")
    public void i_should_see_sorted_result_for_not_matching_option(String sortOption) {
        switch (sortOption) {
            case "Name (A to Z)":
                Assert.assertTrue(this.productsPage.areProductNamesSortedAtoZ());
                break;
            case "Name (Z to A)":
                Assert.assertFalse(this.productsPage.areProductNamesSortedZtoA());
                break;
            case "Price (high to low)":
                Assert.assertFalse(this.productsPage.arePricesSortedHighToLow());
                break;
            case "Price (low to high)":
                Assert.assertFalse(this.productsPage.arePricesSortedLowToHigh());
                break;
            default:
                throw new IllegalArgumentException("Invalid sort option: " + sortOption);
        }
        System.out.println("Sorted by: " + sortOption);
    }


}
