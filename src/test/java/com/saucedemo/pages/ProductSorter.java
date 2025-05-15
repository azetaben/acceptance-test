package com.saucedemo.pages;

import com.saucedemo.webdriverutilities.WebDrv;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

public class ProductSorter {
    private static final Logger log = LogManager.getLogger(CheckoutOverviewPage.class);

    public void sortProducts(String sortOption) {
        Select sortSelect = new Select(WebDrv.getInstance().getWebDriver().findElement(By.className("product_sort_container")));
        if (isValidSortOption(sortOption)) {
            log.info("Selecting sort option: " + sortOption);
            sortSelect.selectByVisibleText(sortOption);
        } else {
            log.error("Invalid sort option: " + sortOption);
            throw new IllegalArgumentException("Invalid sort option: " + sortOption);
        }
    }

    private boolean isValidSortOption(String sortOption) {
        String[] validOptions = {
                "Name (A to Z)",
                "Name (Z to A)",
                "Price (low to high)",
                "Price (high to low)"
        };

        for (String option : validOptions) {
            if (option.equalsIgnoreCase(sortOption)) {
                log.info("Valid sort option: " + sortOption);
                return true;
            }
        }
        return false;
    }


}
