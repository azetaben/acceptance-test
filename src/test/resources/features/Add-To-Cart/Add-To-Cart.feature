@Add2Cart @regression @all
@ShippingCart
Feature: Verify Add-To-Cart Functionality

  @TC_ATC_002
  Scenario: should be able to navigate to products page
    Given I navigate to "https://saucedemo.com/v1/"
    And page url should be "saucedemo.com/v1/"
    And page title should be "Swag Labs"
    And logo is displayed
    And the login form is displayed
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
    And I should be taken to the "Products" page
    And page url should be "v1/inventory.html"
    And I should be taken to the "Products" page
    And I can see products displayed in the page is greater than "0"
    And I tap on "Cart" link
    And page url should be "https://www.saucedemo.com/v1/cart.html"
    And page title should be "Swag Labs"


  @TC_ATC_003
  Scenario: Should be able to add items to cart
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
    And cart should be empty "0"
    Then Cart should be empty
    And I add a product "Sauce Labs Backpack" to the cart
    And I can see "REMOVE" button for product "Sauce Labs Backpack"
    And I add following products to cart:
      | Sauce Labs Onesie        |
      | Sauce Labs Fleece Jacket |
      | Sauce Labs Bike Light    |
    And I remove following products from the cart:
      | Sauce Labs Onesie        |
      | Sauce Labs Fleece Jacket |
    And I can see "2" items in the cart
    And I can see products displayed in the page is greater than "0"
    And I tap on "Cart" link
    And page url should be "https://www.saucedemo.com/v1/cart.html"
    And page title should be "Swag Labs"




