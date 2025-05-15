@login&Logout @all
Feature: Login to top menu toggle links Functionalities

  @@TC_L&LF_013
  Scenario: verify online order flow to cart page
    Given I navigate to "https://saucedemo.com/v1/"
    And page url should be "saucedemo.com/v1/"
    And page title should be "Swag Labs"
    And logo is displayed
    And the login form is displayed
    And I can see the login bot image is displayed
    And login usernames and password are displayed
    And I can see Accepted usernames are:
      | standard_user           |
      | locked_out_user         |
      | problem_user            |
      | performance_glitch_user |
    And I can see Password for all users:
      | secret_sauce |
    When I login with valid credentials as standard user
      | username      | password     |
      | standard_user | secret_sauce |
    And page url should be "v1/inventory.html"
    And I should be taken to the "Products" page
    And I add a product "Sauce Labs Backpack" to the cart
    And I add following products to cart:
      | Sauce Labs Onesie        |
      | Sauce Labs Fleece Jacket |
      | Sauce Labs Bike Light    |
    And I remove following products from the cart:
      | Sauce Labs Onesie        |
      | Sauce Labs Fleece Jacket |
    And I can see "2" items in the cart
    And I can see products displayed in the page is greater than "0"
    And I tap on the toggle button
    And I tap on the cross X button
    And I tap on the toggle button
    And I should see the following links:
      | All Items       |
      | About           |
      | Logout          |
      | Reset App State |
    When I click on the "Reset App State" link
    Then Cart should be empty
    And cart should be empty "0"




