package com.achmadqizwini.cucumber.stepdefinitions;

import com.achmadqizwini.cucumber.pages.CartPage;
import com.achmadqizwini.cucumber.pages.CheckoutPage;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

import java.util.Map;

public class CheckoutSteps {

    private static final Logger logger = LoggerFactory.getLogger(CheckoutSteps.class);
    private final CartPage cartPage;
    private final CheckoutPage checkoutPage;

    public CheckoutSteps() {
        this.cartPage = new CartPage();
        this.checkoutPage = new CheckoutPage();
    }

    @When("user proceeds to checkout")
    public void userProceedsToCheckout() {
        cartPage.clickCheckout();
    }

    @When("user fills checkout information with {string}, {string}, {string}")
    public void userFillsCheckoutInfo(String firstName, String lastName, String postalCode) {
        checkoutPage.fillCheckoutInformation(firstName, lastName, postalCode);
    }

    @When("user fills checkout information with:")
    public void userFillsCheckoutInfoWithTable(io.cucumber.datatable.DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);
        checkoutPage.fillCheckoutInformation(
            data.get("First Name"), 
            data.get("Last Name"), 
            data.get("Postal Code")
        );
    }

    @When("user continues to overview")
    public void userContinuesToOverview() {
        checkoutPage.clickContinue();
    }

    @Then("checkout overview should be displayed")
    public void checkoutOverviewDisplayed() {
        Assert.assertTrue(checkoutPage.isCheckoutStepTwoDisplayed(), "Overview should be displayed");
    }

    @Then("overview should contain product {string}")
    public void overviewContainsProduct(String productName) {
        Assert.assertTrue(checkoutPage.isProductInOverview(productName), 
            "Overview should contain: " + productName);
    }

    @Then("overview should contain {int} product(s)")
    public void overviewContainsProductCount(int count) {
        Assert.assertEquals(checkoutPage.getOverviewItemCount(), count, "Overview item count mismatch");
    }

    @When("user finishes checkout")
    public void userFinishesCheckout() {
        checkoutPage.clickFinish();
    }

    @Then("checkout complete message should be displayed")
    public void checkoutCompleteDisplayed() {
        Assert.assertTrue(checkoutPage.isCheckoutCompleteDisplayed(), "Complete message should be displayed");
    }

    @Then("complete message should contain {string}")
    public void completeMessageContains(String expected) {
        String actual = checkoutPage.getCompleteHeaderText();
        Assert.assertTrue(actual.contains(expected), 
            "Expected '" + expected + "' but got: " + actual);
    }

    @When("user cancels checkout")
    public void userCancelsCheckout() {
        checkoutPage.clickCancelStepOne();
    }

    @Then("error should contain {string}")
    public void errorShouldContain(String expected) {
        String actual = checkoutPage.getErrorMessage();
        Assert.assertTrue(actual.contains(expected), 
            "Expected error to contain '" + expected + "' but got: " + actual);
    }

    @Then("checkout overview should be displayed or error should be shown")
    public void overviewOrError() {
        boolean onOverview = checkoutPage.isCheckoutStepTwoDisplayed();
        boolean hasError = checkoutPage.isErrorDisplayed();
        Assert.assertTrue(onOverview || hasError, "Should be on overview or have error");
    }

    @Then("overview should contain the cheapest product")
    public void overviewContainsCheapestProduct() {
        Assert.assertTrue(checkoutPage.isProductInOverview("Sauce Labs Onesie"), 
            "Overview should contain cheapest product");
    }

    @Then("overview should contain the most expensive product")
    public void overviewContainsMostExpensiveProduct() {
        Assert.assertTrue(checkoutPage.isProductInOverview("Sauce Labs Fleece Jacket"), 
            "Overview should contain most expensive product");
    }
}
