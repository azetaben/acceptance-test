@login&Logout @all
Feature: Login to logout Functionality

  @TC_L&LF_012
  Scenario: navigate from home page to sign up or login page to logout
    Given I navigate to "https://saucedemo.com/v1/"
    And page url should be "saucedemo.com/v1/"
    And page title should be "Swag Labs"
    And logo is displayed
    And the login form is displayed
    And I can see the login bot image is displayed
    And I can see username input field attribute value as "Username"
    And I can see password input field attribute value as "Password"
    And login usernames and password are displayed
    And I can see Accepted usernames are:
      | standard_user           |
      | locked_out_user         |
      | problem_user            |
      | performance_glitch_user |
    And I can see Password for all users:
      | secret_sauce |
    And I login with valid credentials as standard user
      | username      | password     |
      | standard_user | secret_sauce |
    And I should be redirected to products page as "inventory.html"
    And page url should be "v1/inventory.html"
    And I can see "Products" displayed
    And I should see that the product count is greater than 0
    And I tap on the toggle button
    And I tap on the cross X button
    And I tap on the toggle button
    And I should see the following links:
      | All Items       |
      | About           |
      | Logout          |
      | Reset App State |
    When I click on the "Logout" link
    Then page url should be "saucedemo.com/v1/"
    And page title should be "Swag Labs"
