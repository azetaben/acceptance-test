package com.saucedemo.steps;

import com.saucedemo.model.LoginModel;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.pages.TogglePage;
import com.saucedemo.pages.TopNaviLinksPage;
import com.saucedemo.webdriverutilities.WebDrv;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.DataTableType;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;
import java.util.Optional;

public class LoginSteps {
    private LoginPage loginPage;
    private ProductsPage productsPage;
    private TopNaviLinksPage topNaviLinksPage;
    private TogglePage togglePage;

    public LoginSteps() {
        this.loginPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), LoginPage.class);
        this.productsPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), ProductsPage.class);
        this.topNaviLinksPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), TopNaviLinksPage.class);
        this.togglePage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), TogglePage.class);
    }


    @And("I should see the login form displayed")
    @And("the login form is displayed")
    public void loginFormIsDisplayed() {
        Assert.assertTrue(this.loginPage.isLoginFormDisplayed(), "Login form is not displayed");

    }

    @And("I can see the login bot image is displayed")
    public void i_can_see_the_login_bot_image_is_displayed() {
        Assert.assertTrue(this.loginPage.isBotColumImageDisplayed(), "Bot image is not displayed");
    }

    @And("login usernames and password are displayed")
    public void loginUsernamesAndPasswordAreDisplayed() {
        Assert.assertTrue(this.loginPage.isAcceptedUsernamesBlockDisplayed(), "Acceptable usernames are not displayed");
        Assert.assertTrue(this.loginPage.isLoginPasswordBlockDisplayed(), "Password for all users is not displayed");
    }

    @When("I login with valid credentials as standard user")
    public void iLoginWithValidCredentialsAsStandardUser(DataTable dataTable) {
        this.loginPage.enterUsername(dataTable.cell(1, 0));
        this.loginPage.enterPassword(dataTable.cell(1, 1));
        this.productsPage = this.loginPage.clickLoginButton();
    }

    @When("As an accepted user I login with valid credentials")
    public void as_an_accepted_user_i_login_with_valid_credentials(DataTable dataTable) {
        this.loginPage.enterUsername(dataTable.cell(1, 0));
        this.loginPage.enterPassword(dataTable.cell(1, 1));
        this.productsPage = this.loginPage.clickLoginButton();
    }

    @And("I can see Accepted usernames are:")
    public void iCanSeeAcceptedUsernamesAre(DataTable dataTable) {
        Assert.assertTrue(this.loginPage.getAcceptedUsernames().contains(dataTable.cell(0, 0)));
        Assert.assertTrue(this.loginPage.getAcceptedUsernames().contains(dataTable.cell(1, 0)));
        Assert.assertTrue(this.loginPage.getAcceptedUsernames().contains(dataTable.cell(2, 0)));
        Assert.assertTrue(this.loginPage.getAcceptedUsernames().contains(dataTable.cell(3, 0)));
    }

    @Then("I should see an error message {string}")
    public void iShouldSeeAnErrorMessageForEmptyFields(String expectedMessage) {
        String actualMessage = this.loginPage.getLoginErrorMessageText();
        Assert.assertEquals(actualMessage, expectedMessage, "Error message does not match!");
    }

    @When("I click the password visibility toggle")
    public void iClickThePasswordVisibilityToggle() {
        this.loginPage.clickPasswordVisibilityToggle();
    }

    @And("I can see Password for all users:")
    public void iCanSeePasswordForAllUsers(DataTable dataTable) {
        Assert.assertEquals(this.loginPage.getCommonPassword(), dataTable.cell(0, 0));
    }

    @When("I enter valid credentials with username {string} and password {string}")
    public void iEnterValidCredentials(String username, String password) {
        this.loginPage.enterUsername(username);
        this.loginPage.enterPassword(password);
    }

    @Then("{string} should be displayed")
    public void isDisplayed(String loginErrorMessage) {
        Assert.assertEquals(this.loginPage.getLoginErrorMessageText(), loginErrorMessage, "Login error message not displayed");
        Assert.assertTrue(this.loginPage.isLoginErrorMessageDisplayed(), "Login error message not displayed");
    }

    @Then("an error message {string} should be displayed")
    public void anErrorMessageIsisDisplayed(String loginErrorMessage) {
        Assert.assertEquals(this.loginPage.getLoginErrorMessageText(), loginErrorMessage, "Login error message not displayed");
        Assert.assertTrue(this.loginPage.isLoginErrorMessageDisplayed(), "Login error message not displayed");
    }

    @When("I leave the username and password fields empty")
    public void iLeaveTheFieldsEmpty() {
        this.loginPage = PageFactory.initElements(WebDrv.getInstance().getWebDriver(), LoginPage.class);
        this.loginPage.clearUsername();
        this.loginPage.clearPassword();
        this.productsPage = this.loginPage.clickLoginButton();
    }

    @When("I enter invalid credentials with username {string} and password {string}")
    public void iEnterInvalidCredentials(String username, String password) {
        this.loginPage.enterUsername(username);
        this.loginPage.enterPassword(password);
        this.loginPage.clickLoginButton();
    }

    @When("I login with username {string} and {string}")
    public void iLoginWithUsernameAnd(String username, String password) {
        this.loginPage.enterUsername(username);
        this.loginPage.enterPassword(password);
        this.productsPage = this.loginPage.clickLoginButton();
    }

    @Then("I should see {string} is displayed")
    public void iShouldSeeIsDisplayed(String confirmationMessage) {
        Assert.assertEquals(confirmationMessage, this.productsPage.getHeaderTxt(), "Header is not matching");

    }

    @Then("I should see an error message {string} displayed")
    public void i_should_see_an_error_message_displayed(String errorMsg) {
        Assert.assertEquals(this.loginPage.getLoginErrorMessageText(), errorMsg);
    }

    @Then("I should see the username input field")
    public void iShouldSeeTheUsernameInputField() {
        Assert.assertTrue(this.loginPage.isUsernameFieldDisplayed(), "Username field is not displayed.");
    }

    @Then("I should see the {string} button")
    public void iShouldSeeTheButton(String buttonName) {
        Assert.assertTrue(this.loginPage.isLoginButtonDisplayed(buttonName), buttonName + " button is not displayed.");
    }

    @Then("I should see the password input field")
    public void iShouldSeeThePasswordInputField() {
        Assert.assertTrue(this.loginPage.isPasswordInputFieldDisplayed(), "Password field is not displayed.");
    }

    @When("I enter a password in the password field")
    public void iEnterAPasswordInThePasswordField() {
        this.loginPage.enterPassword("password");
    }

    @Then("the password should be visible in plain text")
    public void thePasswordShouldBeVisible() {
        Assert.assertTrue(this.loginPage.isPasswordVisible(), "Password is not visible.");
    }

    @Then("the password should be hidden")
    public void thePasswordShouldBeHidden() {
        Assert.assertFalse(this.loginPage.isPasswordVisible(), "Password is still visible.");
    }

    @When("I click the password visibility toggle again")
    public void iClickThePasswordVisibilityToggleAgain() {
        this.loginPage.clickPasswordVisibilityToggle();

    }

    @When("I click the {string} button")
    public void iClickTheButton(String buttonName) {
        if (buttonName.equals("Login")) {
            this.loginPage.clickLoginButton();
        }
    }

    @When("I enter username {string} and password {string}")
    public void iEnterUsernameAndPassword(String username, String password) {
        this.loginPage.enterUsername(username);
        this.loginPage.enterPassword(password);
    }

    @And("I click on the login button")
    public void iClickOnTheLoginButton() {
        this.loginPage.clickLoginButton();
    }

    @And("I tap {string} button")
    public void iTapLogBtn(String loginButton) {
        Assert.assertTrue(this.loginPage.isLoginButtonDisplayed(loginButton));
        this.loginPage.clickLoginButton();
    }

    @And("I see {string} button is present and visible")
    public void iSeeButtonIsPresentAndVisible(String loginButton) {
        Assert.assertTrue(this.loginPage.isLoginButtonDisplayed(loginButton));
    }

    @Given("I navigate login page and login")
    public void iNavigateLoginPageAndLogin() {
        this.loginPage.enterUsername("standard_user");
        this.loginPage.enterPassword("secret_sauce");
        this.productsPage = this.loginPage.clickLoginButton();
    }

    @DataTableType
    public LoginModel convertLoginModelEntry(List<String> entry) {
        return new LoginModel(entry.get(0), entry.get(1));

    }

    @When("I login in login page")
    public void i_login_in_login_page(List<LoginModel> loginModelList) {
        Optional<LoginModel> loginModelOptional = loginModelList.stream().findFirst();
        if (loginModelOptional.isPresent()) {
            LoginModel loginModel = loginModelOptional.get();
            this.loginPage.enterUsername(loginModel.getUsername());
            this.loginPage.enterPassword(loginModel.getPassword());
            this.productsPage = this.loginPage.clickLoginButton();
        } else {
            throw new IllegalArgumentException("Login model list is empty. Cannot perform login.");
        }
    }

    @And("I can see username input field attribute value as {string}")
    public void iCanSeeUsernameAttributeValueAs(String attrValueUser) {
        Assert.assertEquals(this.loginPage.getUsernameAttributeValue(), attrValueUser, "Username attribute value is not as expected");
    }

    @And("I can see password input field attribute value as {string}")
    public void iCanSeePasswordAttributeValueAs(String attrValuePass) {
        Assert.assertEquals(this.loginPage.getPasswordInputAttributeValue(), attrValuePass, "Password attribute value is not as expected");
    }

    @Then("I should get an Error Message {string}")
    public void i_should_get_an_Error_Message(String errorMessage) {
        this.loginPage.isLoginErrorMessageDisplayed();
        Assert.assertTrue(this.loginPage.getLoginErrorMessageText().contains(errorMessage));
    }


    public void login(String standardUser, String standardUserPassword) {
        this.loginPage.login(standardUser, standardUserPassword);
        this.loginPage.clickLoginButton();
    }

    @When("I enter username and password with {string} and {string}")
    public void i_enter_username_and_password_with(String username, String password) {
        this.productsPage = this.loginPage.login(username, password);
    }

    @When("I enter username and password with {string} and {string} respectively")
    public void i_enter_username_and_password_with_respectively(String username, String password) {
        this.loginPage.enterUsername(username);
        this.loginPage.enterPassword(password);
    }

    @Then("I should be redirected to the login page")
    public void iShouldBeRedirectedToTheLoginPage() {
        Assert.assertTrue(this.loginPage.isLoginFormDisplayed(), "Login form is not displayed after logout");
    }


}
