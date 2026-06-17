package com.achmadqizwini.cucumber.core;

public class TestData {

    private TestData() {}

    public static final String VALID_USERNAME        = "standard_user";
    public static final String VALID_PASSWORD        = "secret_sauce";
    public static final String LOCKED_USERNAME       = "locked_out_user";
    public static final String PROBLEM_USERNAME      = "problem_user";
    public static final String PERFORMANCE_USERNAME  = "performance_glitch_user";

    public static final String ERROR_INVALID_CREDENTIAL = "Epic sadface: Username and password do not match any user in this service";
    public static final String ERROR_LOCKED_USER         = "Epic sadface: Sorry, this user has been locked out.";
    public static final String ERROR_USERNAME_REQUIRED   = "Epic sadface: Username is required";
    public static final String ERROR_PASSWORD_REQUIRED   = "Epic sadface: Password is required";

    public static final String ERROR_FIRST_NAME_REQUIRED  = "Error: First Name is required";
    public static final String ERROR_LAST_NAME_REQUIRED   = "Error: Last Name is required";
    public static final String ERROR_POSTAL_CODE_REQUIRED = "Error: Postal Code is required";

    public static final String BACKPACK_PRODUCT      = "Sauce Labs Backpack";
    public static final String BIKE_LIGHT_PRODUCT    = "Sauce Labs Bike Light";
    public static final String BOLT_SHIRT_PRODUCT    = "Sauce Labs Bolt T-Shirt";
    public static final String FLEECE_JACKET_PRODUCT = "Sauce Labs Fleece Jacket";
    public static final String ONESIE_PRODUCT        = "Sauce Labs Onesie";
    public static final String T_SHIRT_PRODUCT       = "Test.allTheThings() T-Shirt (Red)";

    public static final String BACKPACK_PRICE       = "$29.99";
    public static final String BIKE_LIGHT_PRICE     = "$9.99";
    public static final String BOLT_SHIRT_PRICE     = "$15.99";
    public static final String FLEECE_JACKET_PRICE  = "$49.99";
    public static final String ONESIE_PRICE         = "$7.99";
    public static final String T_SHIRT_PRICE        = "$15.99";

    public static final String CHECKOUT_COMPLETE_MESSAGE = "Thank you for your order!";

    public static final String SORT_NAME_A_TO_Z       = "Name (A to Z)";
    public static final String SORT_NAME_Z_TO_A       = "Name (Z to A)";
    public static final String SORT_PRICE_LOW_TO_HIGH = "Price (low to high)";
    public static final String SORT_PRICE_HIGH_TO_LOW = "Price (high to low)";

    public static final String FIRST_NAME_JOHN  = "John";
    public static final String LAST_NAME_DOE    = "Doe";
    public static final String POSTAL_12345     = "12345";
    public static final String FIRST_NAME_JANE  = "Jane";
    public static final String LAST_NAME_SMITH  = "Smith";
    public static final String POSTAL_90210     = "90210";
    public static final String POSTAL_54321     = "54321";
}
