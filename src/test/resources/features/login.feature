@login @regression
Feature: Login Functionality

  As a user of SauceDemo
  I want to be able to login with my credentials
  So that I can access the product catalog

  Background:
    Given user is on the SauceDemo login page

  @smoke @positive
  Scenario: Login with valid credentials
    When user logs in with username "standard_user" and password "secret_sauce"
    Then user should be redirected to the inventory page

  @positive
  Scenario: Login with problem_user
    When user logs in with username "problem_user" and password "secret_sauce"
    Then user should be redirected to the inventory page

  @positive
  Scenario: Login with performance_glitch_user
    When user logs in with username "performance_glitch_user" and password "secret_sauce"
    Then user should be redirected to the inventory page

  @negative @smoke
  Scenario Outline: Login with invalid credentials
    When user logs in with username "<username>" and password "<password>"
    Then error message should be displayed
    And error message should contain "<expected_error>"
    And user should remain on the login page

    Examples:
      | username        | password      | expected_error                                              |
      | standard_user   | wrong_pass    | Username and password do not match any user in this service |
      | nonexistent     | secret_sauce  | Username and password do not match any user in this service |
      |                 | secret_sauce  | Username is required                                        |
      | standard_user   |               | Password is required                                        |
      |                 |               | Username is required                                        |
      | locked_out_user | secret_sauce  | Sorry, this user has been locked out                        |
      | STANDARD_USER   | secret_sauce  | Username and password do not match any user in this service |
      | standard_user   | SECRET_SAUCE  | Username and password do not match any user in this service |
