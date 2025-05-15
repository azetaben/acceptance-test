package com.saucedemo.pages;

import com.saucedemo.helperUtilities.elements.ElementHelper;
import com.saucedemo.helperUtilities.globalVar.GlobalVarsHelper;
import com.saucedemo.webdriverutilities.WebDrv;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class AboutPage {
    private final WebDriver driver = WebDrv.getInstance().getWebDriver();
    private final ElementHelper elementHelper = new ElementHelper(driver, Duration.ofSeconds(GlobalVarsHelper.getDefaultExplicitTimeout()));

}
