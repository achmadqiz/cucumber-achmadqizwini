@cart @regression
Feature: Shopping Cart Management

  As a user of SauceDemo
  I want to add and remove products from my cart
  So that I can manage my purchases

  Background:
    Given user is logged in as "standard_user"

  @smoke @positive
  Scenario: Add one product to cart
    When user adds "Sauce Labs Backpack" to cart
    Then cart badge should show "1"
    When user opens cart page
    Then cart should contain 1 product
    And cart should contain product "Sauce Labs Backpack"
    And product "Sauce Labs Backpack" price should be "$29.99"

  @smoke @positive
  Scenario: Add multiple products to cart
    When user adds "Sauce Labs Backpack" to cart
    And user adds "Sauce Labs Bike Light" to cart
    Then cart badge should show "2"
    When user opens cart page
    Then cart should contain 2 products
    And cart should contain product "Sauce Labs Backpack"
    And cart should contain product "Sauce Labs Bike Light"

  @positive
  Scenario: Remove product from cart
    Given user has added "Sauce Labs Backpack" to cart
    When user opens cart page
    And user removes "Sauce Labs Backpack" from cart
    Then cart should be empty

  @positive
  Scenario: Continue shopping from cart
    Given user has added "Sauce Labs Backpack" to cart
    When user opens cart page
    And user clicks continue shopping
    Then inventory page should be displayed
    And cart badge should show "1"

  @negative
  Scenario: Cannot add same product twice
    When user adds "Sauce Labs Backpack" to cart
    Then add to cart button should change to remove for "Sauce Labs Backpack"

  @negative
  Scenario: Cart persists after sort
    When user adds "Sauce Labs Backpack" to cart
    And user sorts products by "Price (low to high)"
    Then cart badge should show "1"
