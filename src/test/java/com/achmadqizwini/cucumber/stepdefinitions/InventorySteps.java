package com.achmadqizwini.cucumber.stepdefinitions;

import com.achmadqizwini.cucumber.pages.InventoryPage;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

import java.util.List;

public class InventorySteps {

    private static final Logger logger = LoggerFactory.getLogger(InventorySteps.class);
    private final InventoryPage inventoryPage;

    public InventorySteps() {
        this.inventoryPage = new InventoryPage();
    }

    @Then("inventory page should be displayed")
    public void inventoryPageDisplayed() {
        Assert.assertTrue(inventoryPage.isInventoryPageLoaded(), "Inventory page should be loaded");
    }

    @Then("products should be listed")
    public void productsListed() {
        int count = inventoryPage.getProductCount();
        Assert.assertTrue(count > 0, "Products should be listed, found: " + count);
    }

    @When("user sorts products by {string}")
    public void userSortsProducts(String sortOption) {
        inventoryPage.selectSortOption(sortOption);
    }

    @Then("first product should be {string}")
    public void firstProductShouldBe(String expectedProduct) {
        String actual = inventoryPage.getFirstProductName();
        Assert.assertEquals(actual, expectedProduct, "First product mismatch");
    }

    @Then("first product price should be {string}")
    public void firstProductPriceShouldBe(String expectedPrice) {
        String actual = inventoryPage.getFirstProductPrice();
        Assert.assertEquals(actual, expectedPrice, "First product price mismatch");
    }

    @Then("all products should be sorted by price ascending")
    public void productsSortedByPriceAscending() {
        List<String> prices = inventoryPage.getAllProductPrices();
        Assert.assertFalse(prices.isEmpty(), "Prices should not be empty");

        for (int i = 0; i < prices.size() - 1; i++) {
            double current = parsePrice(prices.get(i));
            double next = parsePrice(prices.get(i + 1));
            Assert.assertTrue(current <= next, 
                "Prices not sorted ascending at index " + i + ": " + current + " > " + next);
        }
    }

    @Then("all products should be sorted by price descending")
    public void productsSortedByPriceDescending() {
        List<String> prices = inventoryPage.getAllProductPrices();
        Assert.assertFalse(prices.isEmpty(), "Prices should not be empty");

        for (int i = 0; i < prices.size() - 1; i++) {
            double current = parsePrice(prices.get(i));
            double next = parsePrice(prices.get(i + 1));
            Assert.assertTrue(current >= next, 
                "Prices not sorted descending at index " + i + ": " + current + " < " + next);
        }
    }

    @When("user adds {string} to cart")
    public void userAddsProductToCart(String productName) {
        inventoryPage.addProductToCart(productName);
    }

    @When("user adds first product to cart")
    public void userAddsFirstProductToCart() {
        String firstProduct = inventoryPage.getFirstProductName();
        inventoryPage.addProductToCart(firstProduct);
    }

    @Then("cart badge should show {string}")
    public void cartBadgeShouldShow(String expectedCount) {
        String actual = inventoryPage.getCartBadgeCount();
        Assert.assertEquals(actual, expectedCount, "Cart badge count mismatch");
    }

    @Then("add to cart button should change to remove for {string}")
    public void addToCartButtonChanged(String productName) {
        inventoryPage.removeProductFromCart(productName);
    }

    @When("user opens cart page")
    public void userOpensCartPage() {
        inventoryPage.openCart();
    }

    private double parsePrice(String price) {
        return Double.parseDouble(price.replace("$", ""));
    }
}
