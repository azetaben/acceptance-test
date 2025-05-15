package com.saucedemo.steps;

import com.saucedemo.helperUtilities.globalVar.GlobalVarsHelper;
import com.saucedemo.pages.*;
import com.saucedemo.utils.PageElementChecker;
import com.saucedemo.webdriverutilities.WebDrv;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class CommonSteps {
    WebDrv webDrv = WebDrv.getInstance();
    TopNaviLinksPage topNaviLinksPage;
    LoginPage loginPage;
    ProductsPage productsPage;
    PageElementChecker pageElementChecker;
    Page page;
    TogglePage togglePage;

    @Before("@CommonSteps")
    private Properties loadProperties() throws IOException {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("my.properties");
        Properties prop = new Properties();
        if (inputStream != null) {
            prop.load(inputStream);
        } else {
            throw new FileNotFoundException("property file '" + "my.properties" + "' not found in the classpath");
        }
        return prop;
    }

    @Given("I navigate to {string}")
    public void i_navigate_to(String url) throws IOException {
        if (WebDrv.getInstance().getWebDriver() == null) {
            webDrv.openBrowser(url);
            page = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), Page.class);
            //ScreenshotUtil.takeScreenshotWithTimestamp(WebDrv.getInstance().getWebDriver(), PathUtil.getScreenshotsDirFileName("screenShot.png"));

        } else {
            WebDrv.getInstance().getWebDriver().manage().deleteAllCookies();
            page = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), Page.class);
            WebDrv.getInstance().getWebDriver().get(url);
            WebDrv.getInstance().getWebDriver().manage().window().maximize();
            WebDrv.getInstance().getWebDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(GlobalVarsHelper.PAGE_LOAD_TIME));
            WebDrv.getInstance().getWebDriver().manage().deleteAllCookies();
            System.out.println("INFO: Navigating to URL: " + url);
        }
    }

    @Then("the page correct heading should be {string}")
    public void the_page_correct_heading_should_be(String heading) throws Throwable {
        checkHeading(heading);
    }

    @Then("I am on the {string} page")
    public void checkHeadingOnThePage(String heading) {
        checkHeading(heading);
    }

    @And("I navigate to next page")
    @Then("I tap on the Continue button")
    public void clickOnContinueButton() throws InterruptedException {
        Page page = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), Page.class);
        page.clickOnContinueButton();
    }

    @And("I click on the Cancel button")
    public void i_click_on_the_continue_button() throws Throwable {
        page.clickCancelButton();
    }

    @And("^I Sign out from my account$")
    @Then("^I tapped on the Sign out link$")
    public void clickOnLogoutLink() {
        togglePage = topNaviLinksPage.clickMenuIcon();
        productsPage = togglePage.clickOnTopLeftMenuItem("Logout");

    }

    @Then("I should be taken to the {string} page")
    public void checkHeading(String heading) {
        page = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), Page.class);
        page.isPageFullyLoaded();
        String expectedHeadingText;
        String lowerCaseInputHeading = heading.toLowerCase(); // Convert once
        switch (lowerCaseInputHeading) {
            case "products":
                expectedHeadingText = "Products";
                break;
            case "cart":
                expectedHeadingText = "Your Cart";
                break;
            case "checkout your information":
            case "checkout: your information": // Allow for slight variations from Gherkin
                expectedHeadingText = "Checkout: Your Information";
                break;
            case "checkout overview":
            case "checkout: overview": // Allow for slight variations
                expectedHeadingText = "Checkout: Overview";
                break;
            case "finish":
                expectedHeadingText = "Finish";
                break;
            default:
                expectedHeadingText = heading;
                System.out.println("INFO: No specific heading mapping for '" + heading + "'. Using the provided string '" + expectedHeadingText + "' directly for assertion.");
                break;
        }
        System.out.println("INFO: Attempting to assert page heading. Expected: '" + expectedHeadingText + "' (derived from input: '" + heading + "')");
        page = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), Page.class);
        page.assertOnHeadingText(expectedHeadingText);
    }


    @Given("I navigate to home page")
    @Given("I navigate to index page")
    @Given("I navigate to login page")
    public void i_navigate_to_login_page() throws IOException {
        if (WebDrv.getInstance().getWebDriver() == null) {
            webDrv.openBrowser(GlobalVarsHelper.getInstance().getURL());
            page = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), Page.class);
            //ScreenshotUtil.takeScreenshotWithTimestamp(WebDrv.getInstance().getWebDriver(), PathUtil.getScreenshotsDirFileName("screenShot.png"));
        } else {
            WebDrv.getInstance().getWebDriver().manage().deleteAllCookies();
            page = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), Page.class);
            Properties properties = loadProperties();
            WebDrv.getInstance().getWebDriver().get(properties.getProperty("uitesting.url"));
        }


    }

    @Given("I login and navigate to products page")
    @Given("I navigate to products page")
    public void i_navigate_to_products_page() {
        webDrv.openBrowser(GlobalVarsHelper.getLoginPageUrl());
        WebDrv.getInstance().getWebDriver().get(GlobalVarsHelper.getLoginPageUrl());
        loginPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), LoginPage.class);
        loginPage.enterUsername(GlobalVarsHelper.getStandardUser());
        loginPage.enterPassword(GlobalVarsHelper.getStandardUserPassword());
        productsPage = loginPage.clickLoginButton();
    }


    @Then("I should be redirected to products page as {string}")
    public void iShouldBeRedirectedToTheProductsPageAs(String urlPath) {
        String currentUrl = WebDrv.getInstance().getWebDriver().getCurrentUrl();
        assert currentUrl != null;
        Assert.assertTrue(currentUrl.contains(urlPath), "User is not redirected to the expected page.");
    }

    @Then("I should be redirected to the products page")
    public void iShouldBeRedirectedToProductsPage() {
        String currentUrl = WebDrv.getInstance().getWebDriver().getCurrentUrl();
        assert currentUrl != null;
        Assert.assertTrue(currentUrl.contains("inventory.html"), "User is not redirected to the expected page.");
    }

    @And("page url and title should be:")
    public void pagePropertiesShouldBeAsFollows(List<Map<String, String>> dataTable) {
        Map<String, String> data = dataTable.get(0);
        Assert.assertEquals(data.get("url"), page.getThisPageUrl(), "Page URL is not as expected");
        Assert.assertEquals(data.get("title"), page.getThisPageTitle(), "Page Title is not as expected");
    }

    @And("page title should be {string}")
    public void pageTitleShouldBe(String expectedTitle) {
        page = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), Page.class);
        Assert.assertEquals(expectedTitle, page.getThisPageTitle());
    }

    @And("page url should be {string}")
    public void pageUrlShouldBe(String expectedPathUrl) {
        page = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), Page.class);
        Assert.assertTrue(page.getThisPageUrl().contains(expectedPathUrl));

    }

    @Then("the page heading should be {string}")
    public void verifyPageHeader(String heading) {
        page = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), Page.class);
        Assert.assertTrue(page.getThisPageSubHeaderText().contains(heading));

    }

    @Then("I should see the page title as {string}")
    public void i_should_see_the_page_title_as(String expectedPageTitle) {
        page = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), Page.class);
        Assert.assertTrue(page.getThisPageTitle().contains(expectedPageTitle));
    }

    @When("I verify the page contains {string}")
    public void iVerifyThePageContains(String expectedText) {
        page = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), Page.class);
        boolean isTextPresent = page.verifyPageContentByText(expectedText);
        Assert.assertTrue(isTextPresent, "The expected text was not found on the page.");
    }

    @And("logo is displayed")
    public void logoIsDisplayed() {
        page = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), Page.class);
        Assert.assertTrue(page.isLogoIsDisplayed());
    }

    @Then("I check for broken buttons, input fields and links on the webpage")
    public void i_check_for_broken_buttons_input_fields_and_links_on_the_webpage() {
        pageElementChecker = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), PageElementChecker.class);
        pageElementChecker.checkBrokenLinks();
        pageElementChecker.findButtons();
        pageElementChecker.findInputFields();
        pageElementChecker.imageValidation();


    }

    @But("I observed perceived load speed performance issue")
    public void withPerformanceIssueConcern() {
        System.out.println("I Perceived load speed performance issue");
    }

    @And("I thought of using Lighthouse tool to measure performance using CDP")
    public void iThoughtOfUsingLightHouseTool() {
        System.out.println("Chrome extension Lighthouse tool in developer tool");
    }
}
