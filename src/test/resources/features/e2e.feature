@e2e @regression
Feature: End-to-End Shopping Flow

  As a user of SauceDemo
  I want to complete a full purchase flow
  So that I can buy products efficiently

  @smoke @positive
  Scenario: Purchase cheapest product
    Given user is logged in as "standard_user"
    When user sorts products by "Price (low to high)"
    Then first product should be "Sauce Labs Onesie"
    When user adds first product to cart
    Then cart badge should show "1"
    When user opens cart page
    And user proceeds to checkout
    And user fills checkout information with "John", "Doe", "12345"
    And user continues to overview
    Then overview should contain the cheapest product
    When user finishes checkout
    Then checkout complete message should be displayed

  @smoke @positive
  Scenario: Purchase most expensive product
    Given user is logged in as "standard_user"
    When user sorts products by "Price (high to low)"
    Then first product should be "Sauce Labs Fleece Jacket"
    When user adds first product to cart
    Then cart badge should show "1"
    When user opens cart page
    And user proceeds to checkout
    And user fills checkout information with "Jane", "Smith", "54321"
    And user continues to overview
    Then overview should contain the most expensive product
    When user finishes checkout
    Then checkout complete message should be displayed
