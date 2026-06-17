package com.achmadqizwini.cucumber.stepdefinitions;

import com.achmadqizwini.cucumber.core.TestData;
import com.achmadqizwini.cucumber.pages.LoginPage;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class LoginSteps {

    private static final Logger logger = LoggerFactory.getLogger(LoginSteps.class);
    private final LoginPage loginPage;

    public LoginSteps() {
        this.loginPage = new LoginPage();
    }

    @Given("user is on the SauceDemo login page")
    public void userIsOnLoginPage() {
        loginPage.navigateToLoginPage();
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page should be displayed");
    }

    @When("user logs in with username {string} and password {string}")
    public void userLogsIn(String username, String password) {
        loginPage.doLogin(username, password);
    }

    @Then("user should be redirected to the inventory page")
    public void userRedirectedToInventory() {
        Assert.assertTrue(loginPage.isLoginSuccessful(), "User should be on inventory page");
    }

    @Then("error message should be displayed")
    public void errorMessageDisplayed() {
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message should be displayed");
    }

    @Then("error message should contain {string}")
    public void errorMessageContains(String expectedError) {
        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(actualError.contains(expectedError),
            "Expected error to contain '" + expectedError + "' but got: " + actualError);
    }

    @Then("user should remain on the login page")
    public void userRemainsOnLoginPage() {
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "User should remain on login page");
    }

    @Given("user is logged in as {string}")
    public void userIsLoggedIn(String username) {
        loginPage.navigateToLoginPage();
        String password = TestData.VALID_PASSWORD;
        loginPage.doLogin(username, password);
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login should be successful");
    }
}
