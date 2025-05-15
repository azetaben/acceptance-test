package com.saucedemo.steps;

import com.saucedemo.helperUtilities.globalVar.GlobalVarsHelper;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.webdriverutilities.WebDrv;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class PerformanceSteps {
    private static final Logger log = LogManager.getLogger(PerformanceSteps.class);
    private final LoginPage loginPage;
    private long startTime;
    private long endTime;

    public PerformanceSteps() {
        this.loginPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), LoginPage.class);

    }

    @Given("I collect performance metrics for {string}")
    public void i_collect_performance_metrics_for(String url) {
        // Navigate to the specified URL
        WebDrv.getInstance().getWebDriver().get(url);

        // Clear any previous performance entries
        ((JavascriptExecutor) WebDrv.getInstance().getWebDriver()).executeScript("performance.clearResourceTimings();");
        ((JavascriptExecutor) WebDrv.getInstance().getWebDriver()).executeScript("performance.clearMarks();");
        ((JavascriptExecutor) WebDrv.getInstance().getWebDriver()).executeScript("performance.clearMeasures();");

        // Optionally, wait for a specific element to ensure the page is loaded
        WebDriverWait wait = new WebDriverWait(WebDrv.getInstance().getWebDriver(), Duration.ofSeconds(GlobalVarsHelper.getExplicitTimeout()));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("login_logo"))); // Adjust the locator as needed
    }

    @Then("the {string} should be less than {long} milliseconds")
    public void the_metric_should_be_less_than(String metric, long threshold) {
        long metricValue = 0;

        // Use JavaScript to retrieve performance metrics
        JavascriptExecutor js = (JavascriptExecutor) WebDrv.getInstance().getWebDriver();

        switch (metric) {
            case "FirstContentfulPaint":
                metricValue = (long) js.executeScript("var entry = performance.getEntriesByName('first-contentful-paint')[0]; return entry ? entry.startTime : 0;");
                break;
            case "LargestContentfulPaint":
                metricValue = (long) js.executeScript("var entry = performance.getEntriesByName('largest-contentful-paint')[0]; return entry ? entry.startTime : 0;");
                break;
            case "Load":
                metricValue = (long) js.executeScript("return performance.timing.loadEventEnd - performance.timing.navigationStart;");
                break;
            case "ScriptDuration":
                metricValue = (long) js.executeScript("return performance.getEntriesByType('script').reduce((total, script) => total + script.duration, 0);");
                break;
            case "Resources":
                metricValue = (long) js.executeScript("return performance.getEntriesByType('resource').length;");
                break;
            case "JSHeapUsedSize":
                metricValue = (long) js.executeScript("return performance.memory.usedJSHeapSize;");
                break;
            default:
                throw new IllegalArgumentException("Unknown metric: " + metric);
        }

        // Assert that the metric value is less than the threshold
        Assert.assertTrue(metricValue < threshold, metric + " exceeded threshold: " + metricValue + " ms");
    }

    @Given("I log in with user {string} and password {string}")
    public void i_log_in_with_user_and_password(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();
    }

    @When("I start performance recording")
    public void i_start_performance_recording() {
        startTime = System.currentTimeMillis();
        log.info("Performance measurement started at " + startTime);
        log.info("Start Time: " + startTime);
    }

    @When("I wait for the inventory page to be displayed")
    public void i_wait_for_the_inventory_page_to_be_displayed() {
        WebDriverWait wait = new WebDriverWait(WebDrv.getInstance().getWebDriver(), Duration.ofSeconds(GlobalVarsHelper.TWO));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));
    }

    @When("I stop performance recording")
    public void i_stop_performance_recording() {
        endTime = System.currentTimeMillis();
        log.info("Performance measurement ended at " + endTime);
        log.info("Duration of login process: " + (endTime - startTime));
    }

    @Then("the {string} during the interaction should be less than {long} milliseconds")
    public void the_interaction_metric_should_be_less_than(String metric, long threshold) {
        long duration = endTime - startTime;
        log.info("Duration of " + metric + ": " + duration);
        log.info("Threshold: " + threshold);
        log.info("Duration is less than threshold");
        Assert.assertTrue(duration < threshold, metric + " exceeded threshold");
    }

    @When("I tap on the login and measure performance to the products page")
    public void i_tap_button_and_measure_performance() {
        startTime = System.currentTimeMillis();
        log.info("Performance measurement started at " + startTime);
        this.loginPage.clickLoginButton();
        endTime = System.currentTimeMillis();
        log.info("Performance measurement ended at " + endTime);
        log.info("Duration of login process: " + (endTime - startTime));
    }

    @Then("I observe page load performance issue as duration time is greater than {string} ms")
    public void i_observe_page_load_performance_issue_for_this_user(String threshold) {
        long duration = endTime - startTime;
        log.info("Duration of login process: " + duration);
        long thresholdValue = Long.parseLong(threshold);
        log.info("Threshold Value: " + threshold);
        log.info("Duration is greater than threshold");
        Assert.assertTrue(duration > thresholdValue, "Performance issue not observed");
    }

}
