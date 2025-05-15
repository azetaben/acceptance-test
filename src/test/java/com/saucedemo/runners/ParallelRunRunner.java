package com.saucedemo.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        monochrome = true, features = {"src/test/resources/features/"},
        glue = {"com.saucedemo.steps"},
        plugin = {"pretty", "html:target/cucumber.html", "json:target/cucumber.json", "html:cucumber_report/cucumber.html", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
        tags = "@ParallelRun")

public class ParallelRunRunner extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();

    }


}
