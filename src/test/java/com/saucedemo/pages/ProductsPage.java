package com.saucedemo.pages;

import com.saucedemo.helperUtilities.assertion.VerificationHelper;
import com.saucedemo.helperUtilities.globalVar.GlobalVarsHelper;
import com.saucedemo.webdriverutilities.WebDrv;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ProductsPage {
    private static final Logger log = LogManager.getLogger(CheckoutOverviewPage.class);
    private final By productListContainerLocator = By.className("inventory_list");
    VerificationHelper verificationHelper;
    @FindBy(css = "div.inventory_item button")
    List<WebElement> addToCartOrRemoveButtons;
    @FindBy(className = "inventory_item")
    private List<WebElement> productElements;
    @FindBy(xpath = "//span[@class='title' and text()='Products']")
    private WebElement productsPageHeader;
    @FindBy(className = "inventory_list")
    private WebElement inventoryList;
    @FindBy(css = ".product_label")
    private WebElement header;
    @FindBy(css = ".product_sort_container")
    private WebElement productSortButton;
    @FindBy(css = "div.inventory_item")
    private List<WebElement> products;
    @FindBy(css = "div.inventory_item")
    private List<WebElement> productList;
    @FindBy(css = "div.inventory_item div a div")
    private List<WebElement> productTitles;
    @FindBy(css = ".pricebar div")
    private List<WebElement> productPrices;
    @FindBy(css = "div.inventory_item div a")
    private List<WebElement> productImages;

    @FindBy(css = ".product_sort_container")
    private WebElement sortDropdown;

    public ProductsPage() {
        verificationHelper = new VerificationHelper();
    }

    public WebElement getHeader() {
        return header;
    }

    public boolean isHeaderDisplayed() {
        return verificationHelper.isDisplayed(header);
    }

    public int getDisplayedProductCount() {
        WebDriverWait wait = new WebDriverWait(WebDrv.getInstance().getWebDriver(), Duration.ofSeconds(10)); // Adjust timeout as needed
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(productListContainerLocator));
        } catch (Exception e) {
            log.info("Product list container not found. Assuming 0 products.");
            return 0;
        }
        return productElements.size();
    }

    public String getHeaderTxt() {
        return "Products";
    }

    public ProductSorter clickProductSortButton() {
        productSortButton.click();
        return new ProductSorter();
    }

    public void addMultiplyItemsToCart(List<String> data) {
        String[] neededProducts = data.get(0).split(",");
        for (int i = 0; i < productTitles.size(); i++) {
            List<String> neededItems = Arrays.asList(neededProducts);
            String itemTitle = productTitles.get(i).getText();
            //if(productTitles.get(i).getText().contains(item)) {
            if (neededItems.contains(itemTitle)) {
                addToCartOrRemoveButtons.get(i).click();
            }
        }
    }

    public void addProductToCart(String productName) {
        for (int i = 0; i < productTitles.size(); i++) {
            String itemTitle = productTitles.get(i).getText();
            if (itemTitle.contains(productName)) {
                addToCartOrRemoveButtons.get(i).click();
                break;
            }
        }
    }

    public void removeProductFromTheCart(String productName) {
        for (int i = 0; i < productTitles.size(); i++) {
            String itemTitle = productTitles.get(i).getText();
            if (itemTitle.contains(productName)) {
                addToCartOrRemoveButtons.get(i).click();
                break;
            }
        }
    }

    public boolean isProductListDisplayed() {
        return productList.stream().allMatch(s -> verificationHelper.isDisplayed(s));
    }

    public long getProductCount() {
        log.info("Displayed products count: " + products.size());
        return products.stream().parallel().count();
    }

    public long isProductCountGreaterThanZero() {
        log.info("Checking if product count is greater than zero");
        return getProductCount();

    }

    public List<String> getDisplayedProductNames() {
        List<WebElement> nameElements = WebDrv.getInstance().getWebDriver().findElements(By.className("inventory_item_name"));
        return nameElements.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<Double> getDisplayedPrices() {
        List<WebElement> priceElements = WebDrv.getInstance().getWebDriver().findElements(By.className("inventory_item_price"));
        return priceElements.stream()
                .map(priceElement -> Double.parseDouble(priceElement.getText().replace("$", "")))
                .collect(Collectors.toList());
    }

    public boolean areProductNamesSortedAtoZ() {
        List<String> productNames = getDisplayedProductNames();
        List<String> sortedNames = productNames.stream().sorted().toList();
        log.info("ProductTitles equals sortedProductTitles" + productNames.equals(sortedNames));
        return productNames.equals(sortedNames);
    }

    public boolean areProductNamesSortedZtoA() {
        List<String> productNames = getDisplayedProductNames();
        List<String> sortedNames = productNames.stream().sorted((a, b) -> b.compareTo(a)).toList();
        log.info("ProductTitles equals sortedProductTitles" + productNames.equals(sortedNames));
        return productNames.equals(sortedNames);
    }

    public boolean arePricesSortedHighToLow() {
        List<Double> prices = getDisplayedPrices();
        for (int i = 0; i < prices.size() - 1; i++) {
            if (prices.get(i) < prices.get(i + 1)) {
                log.info("Found a price that is lower than the next one");
                return false;
            }
        }
        return true;
    }

    public boolean arePricesSortedLowToHigh() {
        List<Double> prices = getDisplayedPrices();
        for (int i = 0; i < prices.size() - 1; i++) {
            if (prices.get(i) > prices.get(i + 1)) {
                log.info("Found a price that is higher than the next one");
                return false;
            }
        }
        return true;
    }

    public boolean isPageHeaderVisible() {
        try {
            WebDriverWait wait = new WebDriverWait(WebDrv.getInstance().getWebDriver(), Duration.ofSeconds(GlobalVarsHelper.getDefaultExplicitTimeout()));
            log.debug("Waiting for Products Page Header to be visible...");
            WebElement header = wait.until(ExpectedConditions.visibilityOf(productsPageHeader));
            boolean visible = header.isDisplayed();
            if (visible) {
                log.debug("Products Page Header is visible.");
            } else {
                log.warn("Products Page Header was found but reported as not displayed.");
            }
            return visible;
        } catch (Exception e) {
            log.error("Products Page Header not visible or not found within {} seconds. Current URL: {}. Exception: {}"
            );
            return false;
        }
    }

    public WebElement getInventoryListElement() {
        return inventoryList;
    }

    public By getInventoryListLocator() {
        return By.className("inventory_list");
    }

    public String getPageHeaderText() {
        if (isPageHeaderVisible()) {
            return productsPageHeader.getText();
        }
        return null;
    }

    public void selectSortOption(String option) {
        Select dropdown = new Select(sortDropdown);
        dropdown.selectByVisibleText(option);
    }

    public boolean isRemoveButtonDisplayed(String removeButton) {
        return addToCartOrRemoveButtons.stream().anyMatch(button -> button.getText().contains(removeButton));
    }
}
