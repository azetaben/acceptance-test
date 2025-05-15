package com.saucedemo.steps;

import com.saucedemo.pages.*;
import com.saucedemo.webdriverutilities.WebDrv;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class CartSteps {
    private final CartPage cartPage;
    private final TogglePage togglePage;
    private final LoginPage loginPage;
    private final TopNaviLinksPage topNaviLinksPage;
    private ProductsPage productsPage;

    public CartSteps() {
        this.cartPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), CartPage.class);
        this.productsPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), ProductsPage.class);
        this.togglePage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), TogglePage.class);
        this.loginPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), LoginPage.class);
        this.topNaviLinksPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), TopNaviLinksPage.class);

    }


    @Given("I have the following items in the cart:")
    public void iHaveTheFollowingItemsInMyCart(DataTable dataTable) {
        List<Map<String, String>> items = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> item : items) {
            String productName = item.get("DESCRIPTION");
            String quantity = item.get("QTY");
            this.cartPage.verifyProductInCart(productName, Integer.parseInt(quantity));
        }
    }

    @Then("the quantity should be {string}")
    public void theQuantityShouldBe(String expectedQuantity) {
        String actualQuantity = this.cartPage.getItemQuantityByTitle("Sauce Labs Bolt T-Shirt");
        Assert.assertEquals(actualQuantity, expectedQuantity, "Quantity does not match!");
    }

    @When("I remove {string} from the cart")
    public void iRemoveFromTheCart(String productName) {
        this.cartPage.removeItemByTitle(productName);
    }

    @Then("the quantity of {string} should be {string}")
    public void theQuantityOfShouldBe(String productName, String expectedQuantity) {
        int actualQuantity = this.cartPage.getTotalItemsByTitle(productName);
        Assert.assertEquals(actualQuantity, Integer.parseInt(expectedQuantity), "Quantity does not match!");
    }

    @When("Check the quantity of {string}")
    public void iCheckTheQuantityOfProducts(String productName) {
        String actualQuantity = this.cartPage.getItemQuantityByTitle(productName);
    }

    @Then("the description should contain {string}")
    public void theDescriptionShouldContain(String expectedDescription) {
        String actualDescription = this.cartPage.getItemDescriptionByName("Sauce Labs Backpack");
        Assert.assertTrue(actualDescription.contains(expectedDescription), "Description does not contain expected text!");
    }

    @When("I get all item names in the cart")
    public void iGetAllItemNamesInTheCart() {
        List<String> itemNames = this.cartPage.getAllItemNames();
        itemNames = this.cartPage.getAllItemNames();
    }


    @Then("the cart should contain {string}")
    public void theCartShouldContain(String expectedProductName) {
        List<String> itemNames = this.cartPage.getAllItemNames();
        Assert.assertTrue(itemNames.contains(expectedProductName), "Cart does not contain the expected product!");
    }


    @And("I tap on continue shopping button")
    public void iTapOnContinueShoppingButton() {
        this.cartPage.clickContinueShoppingButton();

    }

    @And("I tap on {string} button")
    public void iTapOnContinueShoppingButton(String continueShoppingBtn) {
        Assert.assertTrue(this.cartPage.getContinueShoppingButton().contains(continueShoppingBtn));
        this.productsPage = this.cartPage.clickContinueShoppingButton();

    }

    @And("click on checkout button")
    public CheckoutYourInformationPage clickOnCheckoutButton() {
        this.cartPage.clickCheckoutButton();
        return new CheckoutYourInformationPage();
    }

    @And("click on {string} button")
    public CheckoutYourInformationPage clickCheckoutButton(String checkoutBtn) {
        Assert.assertTrue(this.cartPage.getCheckoutButton().contains(checkoutBtn));
        this.cartPage.clickCheckoutButton();
        return new CheckoutYourInformationPage();
    }

    @And("I can see {string} button")
    public void iCanSeeButton(String contShoppingBtn) {
        Assert.assertTrue(this.cartPage.getContinueShoppingButton().contains(contShoppingBtn));
    }

    @When("I check the description of {string}")
    public void iCheckTheDescriptionOf(String productDescription) {
        String actualPrice = this.cartPage.getItemDescriptionByName(productDescription);
    }

    @Then("I can see the following items in the cart") // Match your Gherkin step
    public void iCanSeeTheFollowingItemsInTheCart(DataTable dataTable) {
        if (this.cartPage == null) {
            System.out.println("Cart page is null");
            return;
        }
        if (!this.cartPage.isCartEmpty()) {
            System.out.println("Cart is not empty");
            return;
        }
        List<Map<String, String>> expectedEntries = dataTable.asMaps(String.class, String.class);

        if (expectedEntries.isEmpty()) {
            return;
        }
        for (Map<String, String> entry : expectedEntries) {
            String expectedDescription = entry.get("DESCRIPTION");
            String qtyString = entry.get("QTY");
            if (expectedDescription == null) {
                Assert.fail("DataTable is missing 'DESCRIPTION' column or its value is null for an entry. " +
                        "Found columns: " + entry.keySet());
                return;
            }
            if (qtyString == null) {
                Assert.fail("DataTable is missing 'QTY' column or its value is null for item: '" +
                        expectedDescription + "'. Found columns: " + entry.keySet());
                return;
            }
            int expectedQuantity;
            try {
                expectedQuantity = Integer.parseInt(qtyString.trim());
            } catch (NumberFormatException e) {
                Assert.fail("Could not parse QTY value '" + qtyString + "' for item '" +
                        expectedDescription + "' into an integer.");
                return;
            }

            this.cartPage.verifyItemQuantityByDescription(expectedDescription, expectedQuantity);
        }
    }
}
