package com.achmadqizwini.cucumber.stepdefinitions;

import com.achmadqizwini.cucumber.pages.CartPage;
import com.achmadqizwini.cucumber.pages.InventoryPage;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class CartSteps {

    private static final Logger logger = LoggerFactory.getLogger(CartSteps.class);
    private final CartPage cartPage;
    private final InventoryPage inventoryPage;

    public CartSteps() {
        this.cartPage = new CartPage();
        this.inventoryPage = new InventoryPage();
    }

    @Given("user has added {string} to cart")
    public void userHasAddedProductToCart(String productName) {
        inventoryPage.addProductToCart(productName);
    }

    @Then("cart should contain {int} product(s)")
    public void cartShouldContainProducts(int count) {
        Assert.assertTrue(cartPage.isCartPageLoaded(), "Cart page should be loaded");
        Assert.assertEquals(cartPage.getCartItemCount(), count, "Cart item count mismatch");
    }

    @Then("cart should contain product {string}")
    public void cartShouldContainProduct(String productName) {
        Assert.assertTrue(cartPage.isProductDisplayed(productName), 
            "Cart should contain: " + productName);
    }

    @Then("product {string} price should be {string}")
    public void productPriceShouldBe(String productName, String expectedPrice) {
        String actual = cartPage.getProductPrice(productName);
        Assert.assertEquals(actual, expectedPrice, "Price mismatch for " + productName);
    }

    @When("user removes {string} from cart")
    public void userRemovesProductFromCart(String productName) {
        cartPage.removeProduct(productName);
    }

    @Then("cart should be empty")
    public void cartShouldBeEmpty() {
        Assert.assertEquals(cartPage.getCartItemCount(), 0, "Cart should be empty");
    }

    @When("user clicks continue shopping")
    public void userClicksContinueShopping() {
        cartPage.clickContinueShopping();
    }

    @Then("cart page or inventory page should be displayed")
    public void cartOrInventoryPageDisplayed() {
        boolean onCart = cartPage.isCartPageLoaded();
        boolean onInventory = inventoryPage.isInventoryPageLoaded();
        Assert.assertTrue(onCart || onInventory, "Should be on cart or inventory page");
    }
}
