package com.saucedemo.steps;

import com.saucedemo.utils.PageElementChecker;
import com.saucedemo.webdriverutilities.WebDrv;
import io.cucumber.java.en.Then;
import org.openqa.selenium.support.PageFactory;

public class PageElementSteps {
    private PageElementChecker pageElementChecker;

    public PageElementSteps() {
        this.pageElementChecker = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), PageElementChecker.class);
    }


    @Then("I check for broken links")
    public void i_check_for_broken_links() {
        this.pageElementChecker.checkBrokenLinks();
    }

    @Then("I verify the buttons on the page")
    public void i_find_buttons_on_the_page() {
        pageElementChecker.findButtons();
    }

    @Then("I find input fields on the page")
    public void i_find_input_fields_on_the_page() {
        pageElementChecker.findInputFields();
    }

}
