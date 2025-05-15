package com.saucedemo.pages;

import com.saucedemo.helperUtilities.assertion.VerificationHelper;
import com.saucedemo.webdriverutilities.WebDrv;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class CartPage {
    private static final Logger log = LogManager.getLogger(CartPage.class);
    VerificationHelper verificationHelper = new VerificationHelper();


    @FindBy(id = "cart_items")
    private WebElement cartItemsList;

    @FindBy(css = ".cart_info")
    private WebElement cartInfo;

    @FindBy(id = "empty_cart")
    private WebElement emptyCartMessage;

    @FindBy(id = "cart_contents_container")
    private WebElement cartContentsContainer;

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(className = "cart_quantity_label")
    private WebElement quantityLabel;

    @FindBy(className = "cart_desc_label")
    private WebElement descriptionLabel;

    @FindBy(className = "cart_footer")
    private WebElement cartFooter;

    @FindBy(css = ".btn_action.checkout_button")
    private WebElement checkoutButton;

    @FindBy(css = "a[class='btn_secondary']")
    private WebElement continueShoppingButton;

    public boolean isCartEmpty() {
        return emptyCartMessage.isDisplayed();

    }

    public CheckoutYourInformationPage clickCheckoutButton() {
        checkoutButton.click();
        log.info("Clicked on Checkout button");
        return new CheckoutYourInformationPage();
    }

    public String getItemQuantityByTitle(String productTitle) {
        return cartItems.stream()
                .filter(item -> item.findElement(By.className("inventory_item_name")).getText().equals(productTitle))
                .map(item -> item.findElement(By.className("cart_quantity")).getText())
                .findFirst()
                .orElse("0"); // Return "0" if the item is not found
    }

    public void removeItemByTitle(String productTitle) {
        cartItems.stream()
                .filter(item -> item.findElement(By.className("inventory_item_name")).getText().equals(productTitle))
                .findFirst()
                .ifPresent(item -> item.findElement(By.className("btn_secondary")).click());
    }

    public int getTotalItemsByTitle(String productTitle) {
        return (int) cartItems.stream()
                .filter(item -> item.findElement(By.className("inventory_item_name")).getText().equals(productTitle))
                .count();
    }

    public String getItemPriceByName(String productName) {
        return cartItems.stream()
                .filter(item -> item.findElement(By.className("inventory_item_name")).getText().equals(productName))
                .map(item -> item.findElement(By.className("inventory_item_price")).getText())
                .findFirst()
                .orElse("0.00");
    }

    public String getItemDescriptionByName(String productName) {
        return cartItems.stream()
                .filter(item -> item.findElement(By.className("inventory_item_name")).getText().equals(productName))
                .map(item -> item.findElement(By.className("inventory_item_desc")).getText())
                .findFirst()
                .orElse("No description available");
    }

    public List<String> getAllItemNames() {
        return cartItems.stream()
                .map(item -> item.findElement(By.className("inventory_item_name")).getText())
                .collect(Collectors.toList());
    }

    public String getPriceOfItemByName(String productName) {
        return getItemPriceByName(productName);

    }

    public ProductsPage clickContinueShoppingButton() {
        continueShoppingButton.click();
        log.info("Clicked on Continue Shopping button");
        return new ProductsPage();
    }

    public int getCartItemCount() {
        log.info("Getting count of cart items.");
        return cartItems.size();

    }

    public void verifyProductInCart(String productName, int expectedQuantity) {
        List<WebElement> currentCartItems = this.cartItems; // Use the @FindBy list
        boolean productFound = false;
        log.info("Verifying product '" + productName + "' with quantity " + expectedQuantity + " is in the cart.");
        if (currentCartItems.isEmpty()) {
            log.warn("Cart is empty. Cannot verify product: " + productName);
        } else {
            for (WebElement cartItem : currentCartItems) {
                String itemName = "";
                String itemQuantityStr = "";
                int actualQuantity = 0;
                try {
                    itemName = cartItem.findElement(By.className("inventory_item_name")).getText();
                    itemQuantityStr = cartItem.findElement(By.className("cart_quantity")).getText();
                    itemQuantityStr = itemQuantityStr.trim();
                    actualQuantity = Integer.parseInt(itemQuantityStr);
                    log.debug("Checking cart item: Name='" + itemName + "', Quantity='" + itemQuantityStr + "'");
                    if (itemName.equals(productName) && actualQuantity == expectedQuantity) {
                        log.info("Found matching product: '" + productName + "' with quantity " + actualQuantity);
                        productFound = true;
                        break;
                    }
                } catch (NumberFormatException e) {
                    log.error("Could not parse quantity '" + itemQuantityStr + "' for item '" + itemName + "'. Skipping item.", e);
                } catch (Exception e) {
                    log.error("Error processing cart item. Skipping item.", e);
                }
            }
        }

        if (!productFound) {
            log.error("Verification Failed: Product '" + productName + "' with quantity " + expectedQuantity + " was NOT found in the cart.");
            // Log current cart contents for debugging
            log.debug("Current cart items found:");
            for (WebElement cartItem : currentCartItems) {
                try {
                    String name = cartItem.findElement(By.className("inventory_item_name")).getText();
                    String qty = cartItem.findElement(By.className("cart_quantity")).getText();
                    log.debug("- Item: " + name + ", Qty: " + qty);
                } catch (Exception e) {
                    log.debug("- Error reading details of a cart item.");
                }
            }
        }

        Assert.assertTrue(productFound, "Product '" + productName + "' with quantity " + expectedQuantity + " was not found in the cart.");
    }


    public String getContinueShoppingButton() {
        return verificationHelper.getText(continueShoppingButton);

    }

    public String getCheckoutButton() {
        return verificationHelper.getText(checkoutButton);
    }

    public void verifyItemQuantityByDescription(String expectedDescription, int expectedQuantity) {
        log.info("Verifying cart item: Description='{}', Expected Quantity={}");

        List<WebElement> currentCartItemElements = WebDrv.getInstance().getWebDriver().findElements(By.className("cart_item"));

        if (currentCartItemElements.isEmpty() && expectedQuantity > 0) {
            log.error("Verification FAILED: Cart is empty, but expected item '{}' with quantity {}.");
            Assert.fail("Cart is empty. Expected item '" + expectedDescription +
                    "' with quantity " + expectedQuantity + " not found.");
            return; // Should be unreachable due to Assert.fail
        }

        boolean itemVerified = false;
        for (WebElement cartItemElement : currentCartItemElements) {
            String actualDescription = "";
            String actualQuantityStr = "";
            int actualQuantity = -1;

            try {

                WebElement descriptionElement = cartItemElement.findElement(By.className("inventory_item_name"));
                actualDescription = descriptionElement.getText().trim();

                WebElement quantityElement = cartItemElement.findElement(By.className("cart_quantity"));
                actualQuantityStr = quantityElement.getText().trim();
                actualQuantity = Integer.parseInt(actualQuantityStr);

                log.debug("Checking cart item: Description='{}', Quantity={}");

                if (actualDescription.equals(expectedDescription)) {
                    // Found the item by description, now check quantity
                    if (actualQuantity == expectedQuantity) {
                        log.info("SUCCESS: Verified item '{}' with quantity {}.");
                        itemVerified = true;
                        break;
                    } else {
                        log.error("Verification FAILED for item '{}': Expected quantity {}, but found {}.");
                        Assert.fail("Item '" + expectedDescription + "' found, but quantity is incorrect. " +
                                "Expected: " + expectedQuantity + ", Actual: " + actualQuantity);
                        return;
                    }
                }
            } catch (NoSuchElementException e) {
                log.warn("A cart item element did not contain expected sub-elements (inventory_item_name or cart_quantity). HTML structure might differ for this item. Error: {}");
            } catch (NumberFormatException e) {
                log.warn("Could not parse quantity string '{}' for item '{}' to an integer. Error: {}");
            }
        }

        if (!itemVerified) {
            log.error("Verification FAILED: Item '{}' with quantity {} was NOT found in the cart.");
            logDebugCurrentCartContents(currentCartItemElements);
            Assert.fail("Item '" + expectedDescription + "' with quantity " + expectedQuantity +
                    " was NOT found in the cart.");
        }
    }

    private void logDebugCurrentCartContents(List<WebElement> cartItemElements) {
        if (cartItemElements.isEmpty()) {
            log.debug("Cart was empty during debug logging.");
        } else {
            log.debug("Current cart contents (for debugging failure):");
            for (WebElement itemElement : cartItemElements) {
                try {
                    String desc = itemElement.findElement(By.className("inventory_item_name")).getText().trim();
                    String qty = itemElement.findElement(By.className("cart_quantity")).getText().trim();
                    log.debug("- Item: '{}', Qty: {}");
                } catch (Exception e) {
                    log.debug("- Malformed cart item found during debug logging: {}");
                }
            }
        }
    }

}
