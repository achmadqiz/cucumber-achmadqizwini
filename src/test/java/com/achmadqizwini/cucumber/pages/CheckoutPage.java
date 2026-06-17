package com.achmadqizwini.cucumber.pages;

import org.openqa.selenium.By;

public class CheckoutPage extends BasePage {

    private final By firstNameField   = By.id("first-name");
    private final By lastNameField    = By.id("last-name");
    private final By postalCodeField  = By.id("postal-code");
    private final By continueButton   = By.id("continue");
    private final By errorMessage     = By.cssSelector("[data-test='error']");

    private final By overviewTitle    = By.cssSelector("[data-test='title']");
    private final By finishButton     = By.cssSelector("[data-test='finish']");
    private final By cancelButton     = By.cssSelector("[data-test='cancel']");
    private final By overviewItems    = By.cssSelector("[data-test='inventory-item-name']");
    private final By itemTotalLabel   = By.cssSelector("[data-test='subtotal-label']");
    private final By taxLabel         = By.cssSelector("[data-test='tax-label']");
    private final By totalLabel       = By.cssSelector("[data-test='total-label']");

    private final By completeHeader   = By.cssSelector("[data-test='complete-header']");
    private final By backHomeButton   = By.cssSelector("[data-test='back-to-products']");

    public CheckoutPage enterFirstName(String value) {
        typeText(firstNameField, value);
        return this;
    }

    public CheckoutPage enterLastName(String value) {
        typeText(lastNameField, value);
        return this;
    }

    public CheckoutPage enterPostalCode(String value) {
        typeText(postalCodeField, value);
        return this;
    }

    public CheckoutPage fillCheckoutInformation(String firstName, String lastName, String postalCode) {
        logger.info("Filling checkout info: {} {} {}", firstName, lastName, postalCode);
        enterFirstName(firstName)
            .enterLastName(lastName)
            .enterPostalCode(postalCode);
        return this;
    }

    public CheckoutPage clickContinue() {
        logger.info("Clicking CONTINUE");
        click(continueButton);
        return this;
    }

    public void clickCancelStepOne() {
        logger.info("Clicking CANCEL on step one");
        click(cancelButton);
    }

    public CheckoutPage clickFinish() {
        logger.info("Clicking FINISH");
        click(finishButton);
        return this;
    }

    public CartPage clickCancelStepTwo() {
        logger.info("Clicking CANCEL on step two");
        click(cancelButton);
        return new CartPage();
    }

    public InventoryPage clickBackHome() {
        logger.info("Clicking BACK HOME");
        click(backHomeButton);
        return new InventoryPage();
    }

    public boolean isCheckoutStepOneDisplayed() {
        return isDisplayed(firstNameField) && isDisplayed(continueButton);
    }

    public boolean isCheckoutStepTwoDisplayed() {
        return isDisplayed(overviewTitle) || isDisplayed(finishButton);
    }

    public boolean isCheckoutCompleteDisplayed() {
        return isDisplayed(completeHeader);
    }

    public String getCompleteHeaderText() {
        return getText(completeHeader);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }

    public boolean isProductInOverview(String productName) {
        return findAll(overviewItems).stream().anyMatch(e -> e.getText().equals(productName));
    }

    public int getOverviewItemCount() {
        return findAll(overviewItems).size();
    }

    public String getItemTotalText() { return getText(itemTotalLabel); }
    public String getTaxText()       { return getText(taxLabel); }
    public String getTotalText()     { return getText(totalLabel); }
}
