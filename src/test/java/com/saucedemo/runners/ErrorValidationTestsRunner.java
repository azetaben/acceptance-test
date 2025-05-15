package com.saucedemo.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        monochrome = true, features = {"src/test/resources/features/Login-Logout/"},
        glue = {"com.saucedemo.steps"},
        plugin = {"pretty",
                "html:target/cucumber.html",
                "json:target/cucumber.json",
                "html:cucumber_report/cucumber.html",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
        tags = "@ErrorValidation")
public class ErrorValidationTestsRunner extends AbstractTestNGCucumberTests {

}
