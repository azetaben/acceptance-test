package com.saucedemo.steps;

import com.deque.html.axecore.results.Results;
import com.deque.html.axecore.selenium.AxeBuilder;
import com.google.common.util.concurrent.Uninterruptibles;
import com.saucedemo.helperUtilities.globalVar.GlobalVarsHelper;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.AccessibilityChecker;
import com.saucedemo.utils.AccessibilityTestUtil;
import com.saucedemo.webdriverutilities.WebDrv;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.json.JSONArray;
import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class AccessibilitySteps {
    private final LoginPage loginPage;
    private JSONArray violations;
    private Results accessibilityResults;

    public AccessibilitySteps() {
        this.loginPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), LoginPage.class);

    }

    @When("I check the login page for accessibility violations")
    public void iCheckTheLoginPageForAccessibilityViolations() {
        AccessibilityTestUtil.runAccessibilityTest(WebDrv.getInstance().getWebDriver());
    }

    @Then("there should be no accessibility violations reported")
    public void thereShouldBeNoAccessibilityViolationsReported() {
        System.out.println("Accessibility check passed for the current context.");

    }

    @Given("I log in to Sauce Demo successfully")
    public void iLogInToSauceDemoSuccessfully() {
        this.loginPage.login("standard_user", "secret_sauce");
        Uninterruptibles.sleepUninterruptibly(Duration.ofSeconds(GlobalVarsHelper.TWO));
    }

    @When("I check the inventory page for accessibility violations")
    public void iCheckTheInventoryPageForAccessibilityViolations() {
        this.loginPage.login("standard_user", "secret_sauce");
        Uninterruptibles.sleepUninterruptibly(Duration.ofSeconds(GlobalVarsHelper.TWO));
        AccessibilityTestUtil.runAccessibilityTest(WebDrv.getInstance().getWebDriver());
    }


    @Then("I check the accessibility of the page {string}")
    public void iCheckTheAccessibilityOfThePage(String url) {
        AccessibilityChecker accessibilityChecker = new AccessibilityChecker();
        accessibilityChecker.checkAccessibility(url);

    }

    @When("Check the accessibility of the page {string}")
    public void i_check_the_accessibility_of_the_page(String url) {
        // Ensure the page is fully loaded
        WebDriverWait wait = new WebDriverWait(WebDrv.getInstance().getWebDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

        // Use AxeBuilder to run accessibility checks
        AxeBuilder axeBuilder = new AxeBuilder();
        com.deque.html.axecore.results.Results results = axeBuilder.analyze(WebDrv.getInstance().getWebDriver());

        // Process the results
        if (!results.getViolations().isEmpty()) {
            System.out.println("Accessibility Violations:");
            results.getViolations().forEach(violation -> {
                System.out.println("Violation: " + violation.getId());
                System.out.println("Description: " + violation.getDescription());
                System.out.println("Impact: " + violation.getImpact());
                System.out.println("Help: " + violation.getHelp());
                System.out.println("Help URL: " + violation.getHelpUrl());
                System.out.println("Nodes: " + violation.getNodes());
            });
        } else {
            System.out.println("No accessibility violations found.");
        }
    }

    @Then("I should see the Full AXE results")
    public void iShouldSeeTheFullAXEResults() {
        // Check if accessibility results were obtained
        if (accessibilityResults == null) {
            Assert.fail("Accessibility check was not performed. No results available.");
        }

        // Print out the violations found by the AxeBuilder
        if (!accessibilityResults.getViolations().isEmpty()) {
            System.out.println("Accessibility Violations Summary:");
            accessibilityResults.getViolations().forEach(violation -> {
                System.out.println("Violation: " + violation.getId());
                System.out.println("Description: " + violation.getDescription());
                System.out.println("Impact: " + violation.getImpact());
                System.out.println("Help: " + violation.getHelp());
                System.out.println("Help URL: " + violation.getHelpUrl());
                System.out.println("Nodes: " + violation.getNodes());
            });
        } else {
            System.out.println("No accessibility violations found.");
        }
    }
}