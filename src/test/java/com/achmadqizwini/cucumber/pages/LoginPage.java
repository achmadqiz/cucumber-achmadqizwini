package com.achmadqizwini.cucumber.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final By usernameField    = By.id("user-name");
    private final By passwordField    = By.id("password");
    private final By loginButton      = By.id("login-button");
    private final By errorMessage     = By.cssSelector("[data-test='error']");
    private final By inventoryTitle   = By.className("title");

    public LoginPage() {
        super();
    }

    public LoginPage navigateToLoginPage() {
        navigateTo("https://www.saucedemo.com/");
        return this;
    }

    public LoginPage enterUsername(String username) {
        typeText(usernameField, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        typeText(passwordField, password);
        return this;
    }

    public LoginPage clickLogin() {
        click(loginButton);
        return this;
    }

    public LoginPage doLogin(String username, String password) {
        logger.info("Performing login with user: {}", username);
        enterUsername(username)
            .enterPassword(password)
            .clickLogin();
        return this;
    }

    public boolean isLoginSuccessful() {
        return isDisplayed(inventoryTitle);
    }

    public boolean isLoginPageDisplayed() {
        return isDisplayed(usernameField) && isDisplayed(passwordField) && isDisplayed(loginButton);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }
}
