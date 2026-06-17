package com.achmadqizwini.cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends BasePage {

    private final By cartTitle           = By.cssSelector("[data-test='title']");
    private final By itemNames           = By.cssSelector("[data-test='inventory-item-name']");
    private final By itemPrices          = By.cssSelector("[data-test='inventory-item-price']");
    private final By checkoutButton      = By.cssSelector("[data-test='checkout']");
    private final By continueShoppingBtn = By.cssSelector("[data-test='continue-shopping']");

    public boolean isCartPageLoaded() {
        boolean loaded = isDisplayed(cartTitle) || isDisplayed(checkoutButton);
        logger.info("Cart page loaded: {}", loaded);
        return loaded;
    }

    public int getCartItemCount() {
        int count = findAll(itemNames).size();
        logger.debug("Cart item count: {}", count);
        return count;
    }

    public boolean isProductDisplayed(String productName) {
        List<WebElement> names = findAll(itemNames);
        boolean found = names.stream().anyMatch(e -> e.getText().equals(productName));
        logger.debug("Product '{}' in cart: {}", productName, found);
        return found;
    }

    public String getProductPrice(String productName) {
        List<WebElement> names  = findAll(itemNames);
        List<WebElement> prices = findAll(itemPrices);
        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).getText().equals(productName) && i < prices.size()) {
                return prices.get(i).getText();
            }
        }
        logger.warn("Price not found for '{}'", productName);
        return "";
    }

    public CheckoutPage clickCheckout() {
        logger.info("Clicking CHECKOUT button");
        click(checkoutButton);
        return new CheckoutPage();
    }

    public InventoryPage clickContinueShopping() {
        logger.info("Clicking CONTINUE SHOPPING button");
        click(continueShoppingBtn);
        return new InventoryPage();
    }

    public CartPage removeProduct(String productName) {
        By removeBtn = By.xpath(
            "//div[text()='" + productName + "']/ancestor::div[@class='cart_item']//button[contains(@data-test, 'remove')]"
        );
        logger.info("Removing '{}' from cart", productName);
        click(removeBtn);
        return this;
    }

    public boolean isCheckoutButtonDisplayed() {
        return isDisplayed(checkoutButton);
    }

    public List<String> getCartProductNames() {
        return findAll(itemNames).stream().map(WebElement::getText).toList();
    }
}
