@inventory @regression
Feature: Inventory Product Management

  As a user of SauceDemo
  I want to browse and sort products
  So that I can find products easily

  Background:
    Given user is logged in as "standard_user"

  @smoke @positive
  Scenario: View inventory page
    Then inventory page should be displayed
    And products should be listed

  @positive @sort
  Scenario: Sort products by Name Z to A
    When user sorts products by "Name (Z to A)"
    Then first product should be "Test.allTheThings() T-Shirt (Red)"

  @positive @sort
  Scenario: Sort products by Price Low to High
    When user sorts products by "Price (low to high)"
    Then first product should be "Sauce Labs Onesie"
    And first product price should be "$7.99"

  @positive @sort
  Scenario: Sort products by Name A to Z
    When user sorts products by "Name (A to Z)"
    Then first product should be "Sauce Labs Backpack"

  @positive @sort
  Scenario: Sort products by Price High to Low
    When user sorts products by "Price (high to low)"
    Then first product should be "Sauce Labs Fleece Jacket"
    And first product price should be "$49.99"

  @positive @sort
  Scenario: Verify all products sorted by Price Low to High
    When user sorts products by "Price (low to high)"
    Then all products should be sorted by price ascending

  @positive @sort
  Scenario: Verify all products sorted by Price High to Low
    When user sorts products by "Price (high to low)"
    Then all products should be sorted by price descending
