package com.saucedemo.steps;

import com.saucedemo.helperUtilities.logger.LoggerHelper;
import com.saucedemo.pages.PageManager;
import com.saucedemo.performance.PerformanceNavigationContext;
import com.saucedemo.utils.PathUtil;
import com.saucedemo.webdriverutilities.WebDrv;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import org.apache.log4j.Appender;
import org.apache.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

public class Hooks {
    private static volatile boolean startupLogCheckPrinted = false;
    Logger log = LoggerHelper.getLogger(Hooks.class);

    @After
    public void endTest(Scenario scenario) {
        attachPerfTimings(scenario);
        attachScreenshot(scenario);
        closeDriver();
    }

    private void attachPerfTimings(Scenario scenario) {
        try {
            // Capture any final navigation state at scenario end.
            PerformanceNavigationContext.recordIfUrlChanged(WebDrv.getInstance().getWebDriver(), scenario.getName(), "afterScenario");

            String json = PerformanceNavigationContext.toJson();
            scenario.attach(json.getBytes(java.nio.charset.StandardCharsets.UTF_8), "application/json", "navigation-timings");

            Path outDir = Paths.get(PathUtil.getProjectRootDir(), "target", "performance-metrics");
            PerformanceNavigationContext.flushToFile(outDir);
        } catch (Exception e) {
            log.warn("Failed to attach/write navigation timing metrics for scenario: " + scenario.getName(), e);
        } finally {
            PerformanceNavigationContext.clear();
        }
    }

    private void attachScreenshot(Scenario scenario) {
        org.openqa.selenium.WebDriver driver = WebDrv.getInstance().getWebDriver();
        if (driver == null) {
            log.warn("No active WebDriver - skipping screenshot for scenario: " + scenario.getName());
            return;
        }
        String label = scenario.isFailed() ? "Failed Scenario Screenshot" : "Passed Scenario Screenshot";
        log.info(scenario.getName() + (scenario.isFailed() ? " FAILED" : " PASSED"));
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", label);
        } catch (WebDriverException e) {
            log.error("Failed to capture screenshot for scenario '" + scenario.getName() + "': " + e.getMessage(), e);
        }
    }

    private void closeDriver() {
        if (WebDrv.getInstance().getWebDriver() != null) {
            log.info("Closing the browser...");
            WebDrv.getInstance().closeCurrentDriver();
            PageManager.getInstance().clear();
            log.info("Browser closed.");
        }
    }

    @Before
    public void startTest(Scenario scenario) throws IOException {
        if (WebDrv.getInstance().getWebDriver() != null) {
            log.warn("WebDriver was not closed after the previous scenario. Forcing cleanup before: " + scenario.getName());
            WebDrv.getInstance().closeCurrentDriver();
            PageManager.getInstance().clear();
        }
        logLoggingBootstrapDetails();
        log.info("Starting Scenario: " + scenario.getName());
        PerformanceNavigationContext.beginScenario(scenario.getName());

    }

    @AfterStep
    public void recordNavigationTimingAfterStep(Scenario scenario) {
        // "Every page navigation" - this hook runs after each step and records metrics when URL changes.
        PerformanceNavigationContext.recordIfUrlChanged(WebDrv.getInstance().getWebDriver(), scenario.getName(), "afterStep");
    }

    private void logLoggingBootstrapDetails() {
        if (startupLogCheckPrinted) {
            return;
        }
        synchronized (Hooks.class) {
            if (startupLogCheckPrinted) {
                return;
            }

            Logger rootLogger = Logger.getRootLogger();
            List<String> appenders = new ArrayList<>();
            Enumeration<?> appenderEnumeration = rootLogger.getAllAppenders();
            while (appenderEnumeration != null && appenderEnumeration.hasMoreElements()) {
                Object next = appenderEnumeration.nextElement();
                if (next instanceof Appender appender) {
                    appenders.add(appender.getName() + "(" + appender.getClass().getSimpleName() + ")");
                }
            }
            if (appenders.isEmpty()) {
                appenders.add("NONE");
            }

            String explicitConfig = System.getProperty("log4j.configurationFile");
            ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
            URL log4j2Resource = classLoader.getResource("log4j2.properties");
            URL log4j1Resource = classLoader.getResource("config/log4j.properties");

            String diagnostics = "[LOGGER-BOOTSTRAP] level=" + rootLogger.getLevel()
                    + ", appenders=" + appenders
                    + ", -Dlog4j.configurationFile=" + (explicitConfig != null ? explicitConfig : "<not-set>")
                    + ", classpath:log4j2.properties=" + (log4j2Resource != null ? log4j2Resource : "<not-found>")
                    + ", classpath:config/log4j.properties=" + (log4j1Resource != null ? log4j1Resource : "<not-found>");

            // Print to both logger and stdout so diagnostics are visible even if appenders are misconfigured.
            log.info(diagnostics);

            startupLogCheckPrinted = true;
        }
    }
}
