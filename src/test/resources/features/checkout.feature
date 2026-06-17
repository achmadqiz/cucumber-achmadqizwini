@checkout @regression
Feature: Checkout Process

  As a user of SauceDemo
  I want to complete the checkout process
  So that I can purchase products

  Background:
    Given user is logged in as "standard_user"
    And user has added "Sauce Labs Backpack" to cart

  @smoke @positive
  Scenario: Complete checkout with one product
    When user opens cart page
    And user proceeds to checkout
    And user fills checkout information with:
      | First Name | Last Name | Postal Code |
      | John       | Doe       | 12345       |
    And user continues to overview
    Then checkout overview should be displayed
    And overview should contain product "Sauce Labs Backpack"
    When user finishes checkout
    Then checkout complete message should be displayed
    And complete message should contain "Thank you for your order!"

  @positive
  Scenario: Complete checkout with multiple products
    Given user has added "Sauce Labs Bike Light" to cart
    When user opens cart page
    And user proceeds to checkout
    And user fills checkout information with "John", "Doe", "12345"
    And user continues to overview
    Then overview should contain 2 products
    When user finishes checkout
    Then checkout complete message should be displayed

  @positive
  Scenario: Cancel checkout from step one
    When user opens cart page
    And user proceeds to checkout
    And user cancels checkout
    Then cart page or inventory page should be displayed

  @negative
  Scenario: Checkout with empty first name
    When user opens cart page
    And user proceeds to checkout
    And user fills checkout information with "", "Doe", "12345"
    And user continues to overview
    Then error message should be displayed
    And error should contain "First Name is required"

  @negative
  Scenario: Checkout with empty last name
    When user opens cart page
    And user proceeds to checkout
    And user fills checkout information with "John", "", "12345"
    And user continues to overview
    Then error message should be displayed
    And error should contain "Last Name is required"

  @negative
  Scenario: Checkout with empty postal code
    When user opens cart page
    And user proceeds to checkout
    And user fills checkout information with "John", "Doe", ""
    And user continues to overview
    Then error message should be displayed
    And error should contain "Postal Code is required"

  @negative
  Scenario: Checkout with all fields empty
    When user opens cart page
    And user proceeds to checkout
    And user continues to overview
    Then error message should be displayed
    And error should contain "First Name is required"

  @negative
  Scenario: Checkout with special characters
    When user opens cart page
    And user proceeds to checkout
    And user fills checkout information with "<script>alert('xss')</script>", "!@#$%^&*()", "12345"
    And user continues to overview
    Then checkout overview should be displayed or error should be shown
