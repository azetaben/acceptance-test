package com.saucedemo.pages;

import com.google.common.util.concurrent.Uninterruptibles;
import com.saucedemo.helperUtilities.assertion.VerificationHelper;
import com.saucedemo.utils.PerformanceUtil;
import com.saucedemo.webdriverutilities.WebDrv;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.Objects;

public class LoginPage {
    private static final Logger log = LogManager.getLogger(CheckoutOverviewPage.class);
    VerificationHelper verificationHelper = new VerificationHelper();
    private WebDriver driver = WebDrv.getInstance().getWebDriver();


    @FindBy(tagName = "body")
    private WebElement body;

    @FindBy(css = "#login_button_container")
    private WebElement loginForm;

    @FindBy(css = "#login_credentials")
    private WebElement acceptedUsernamesBlock;

    @FindBy(css = ".login_password")
    private WebElement loginPasswordBlock;

    @FindBy(className = "error-message-container")
    private WebElement errorMessageContainer;

    @FindBy(className = "password-toggle")
    private WebElement passwordVisibilityToggle;

    @FindBy(css = ".bot_column")
    private WebElement botColumnImage;

    @FindBy(id = "user-name")
    private WebElement usernameInputField;

    @FindBy(css = "[placeholder='Username']")
    private WebElement usernameInputFieldPlaceHolder;

    @FindBy(id = "password")
    private WebElement passwordInputField;

    @FindBy(css = "[placeholder='Password']")
    private WebElement passwordPlaceHolder;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "h4")
    private WebElement credentialHeaders;

    @FindBy(xpath = "//div[@id='login_credentials']/h4")
    private WebElement acceptedUsernamesHeader;

    @FindBy(xpath = "//div[@id='login_credentials']")
    private WebElement acceptedUsernamesContainer;

    @FindBy(xpath = "//div[@class='login_password']/h4")
    private WebElement PasswordForAllUsersHeader;

    @FindBy(xpath = "//div[@class='login_password']")
    private WebElement commonPassword;

    @FindBy(xpath = "//*[@id='login_credentials']/text()[1]")
    private WebElement standardUser;

    @FindBy(xpath = "//*[@id='login_credentials']/br[2]")
    private WebElement lockedOutUser;

    @FindBy(css = "h3[data-test='error']")
    private WebElement loginErrorWarningMessage;

    @FindBy(xpath = "//*[@id='login_credentials']/br[3]")
    private WebElement problemUser;

    @FindBy(xpath = "//*[@id='login_credentials']/br[4]")
    private WebElement performanceGlitchUser;

    public String getBodyText() {
        return body.getText();
    }


    public void enterUsername(String username) {
        usernameInputField.clear();
        usernameInputField.sendKeys(username);
        log.info("Entered username: " + username);
    }

    public void enterPassword(String password) {
        passwordInputField.clear();
        passwordInputField.sendKeys(password);
        log.info("Entered password: " + password);
    }

    public void clickOnLoginButton() {
        log.info("Clicking on login button");
        Uninterruptibles.sleepUninterruptibly(Duration.ofSeconds(2));
        loginButton.click();
        log.info("Clicked on login button");
    }

    public ProductsPage clickLoginButton() {
        loginButton.click();
        log.info("Clicked on login button");
        return new ProductsPage();
    }


    public String getAcceptedUsernames() {
        return verificationHelper.getText(acceptedUsernamesContainer);

    }

    public String getCommonPassword() {
        return commonPassword.getText().split("\n")[1];
    }

    public String getStandardUserText() {
        return verificationHelper.getText(standardUser);
    }

    public String getLockedOutUser() {
        return verificationHelper.getText(lockedOutUser);
    }

    public String getProblemUser() {
        return verificationHelper.getText(problemUser);
    }

    public String getPerformanceGlitchUser() {
        return verificationHelper.getText(performanceGlitchUser);
    }

    public boolean isBotColumImageDisplayed() {
        return verificationHelper.isDisplayed(botColumnImage);
    }

    public boolean isLoginFormDisplayed() {
        return verificationHelper.isDisplayed(loginForm);
    }


    public boolean isAcceptedUsernamesBlockDisplayed() {
        return verificationHelper.isDisplayed(acceptedUsernamesBlock);
    }

    public boolean isLoginPasswordBlockDisplayed() {
        return verificationHelper.isDisplayed(loginPasswordBlock);
    }

    public String getLoginErrorMessageText() {
        return verificationHelper.getText(loginErrorWarningMessage);
    }

    public boolean isLoginErrorMessageDisplayed() {
        return verificationHelper.isDisplayed(loginErrorWarningMessage);
    }

    public void clearUsername() {
        usernameInputField.clear();
        log.info("Cleared username input field");
    }

    public void clearPassword() {
        passwordInputField.clear();
        log.info("Cleared password input field");
    }

    public void clickPasswordVisibilityToggle() {
        passwordVisibilityToggle.click();
        log.info("Clicked password visibility toggle");
    }

    public boolean isPasswordVisible() {
        return Objects.equals(passwordInputField.getDomAttribute("type"), "text");
    }

    public boolean isUsernameFieldDisplayed() {
        return verificationHelper.isDisplayed(usernameInputField);
    }

    public boolean isPasswordInputFieldDisplayed() {
        return verificationHelper.isDisplayed(passwordInputField);
    }

    public boolean isLoginButtonDisplayed(String buttonName) {
        if (buttonName.equals("Login")) {
            return verificationHelper.isDisplayed(loginButton);
        }
        return false;

    }


    public String getCssValueBgColor(String bgColor) {
        return loginButton.getCssValue(bgColor);

    }

    public String getCssValueColour(String colour) {
        return loginButton.getCssValue(colour);
    }


    public String getUsernameAttributeValue() {
        return verificationHelper.getDomAttribute(usernameInputFieldPlaceHolder, "placeholder");
    }

    public String getPasswordInputAttributeValue() {
        return verificationHelper.getDomAttribute(passwordPlaceHolder, "placeholder");

    }

    public void tapOnLoginButton() {
        loginButton.click();
        loginButton.isSelected();
    }

    public String getLoginButtonText() {
        return verificationHelper.getText(loginButton);
    }


    public String getUsernameInputFieldValue() {
        return verificationHelper.getDomAttribute(usernameInputField, "value");
    }

    public ProductsPage login(String username, String password) {
        clearUsername();
        enterUsername(username);
        clearPassword();
        enterPassword(password);
        clickLoginButton();
        log.info("Logged in successfully");
        return new ProductsPage();
    }

    public long measureLoginPerformance(String url) {
        log.info("Measuring login performance...");
        return PerformanceUtil.measurePageLoadTime(driver, url);
    }


}