package com.saucedemo.steps;

import com.saucedemo.helperUtilities.logger.LoggerHelper;
import com.saucedemo.webdriverutilities.WebDrv;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;

import java.io.IOException;

public class Hooks {
    Logger log = LoggerHelper.getLogger(Hooks.class);

    @After
    public void endTest(Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                log.info(scenario.getName() + " is Failed");
                final byte[] screenshot =
                        ((TakesScreenshot) WebDrv.getInstance().getWebDriver())
                                .getScreenshotAs(OutputType.BYTES);
                scenario.attach(
                        screenshot,
                        "image/png",
                        "Failed Scenario Screenshot");
            } catch (WebDriverException e) {
                e.printStackTrace();
            }
        } else {
            try {
                log.info(scenario.getName() + " is pass");
                final byte[] screenshot =
                        ((TakesScreenshot) WebDrv.getInstance().getWebDriver())
                                .getScreenshotAs(OutputType.BYTES);
                scenario.attach(
                        screenshot,
                        "image/png",
                        "Passed Scenario Screenshot");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (WebDrv.getInstance().getWebDriver() != null) {
            log.info("Closing the browser...");
            WebDrv.getInstance().getWebDriver().quit();
            WebDrv.setInstance();
            log.info("Browser closed.");

        }

    }

    @Before
    public void startTest(Scenario scenario) throws IOException {
        log.info("Starting Scenario: " + scenario.getName());

    }


}
