package com.saucedemo.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        monochrome = true, features = {"src/test/resources/features/"},
        glue = {"com.saucedemo.steps"},
        plugin = {"pretty",
                "html:target/cucumber.html",
                "json:target/cucumber.json",
                "html:cucumber_report/cucumber.html",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        // tags = "@Smoke or @Regression",
        // tags = "@Smoke and @Regression",
        // tags = "@Smoke not @Regression",
        // tags = "not @Regression",
        tags = "@all or @Regression")
public class MainRunner extends AbstractTestNGCucumberTests {

}
