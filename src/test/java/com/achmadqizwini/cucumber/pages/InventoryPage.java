package com.achmadqizwini.cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InventoryPage extends BasePage {

    private final By inventoryTitle    = By.className("title");
    private final By sortDropdown     = By.cssSelector("[data-test='product-sort-container']");
    private final By cartBadge        = By.cssSelector("[data-test='shopping-cart-badge']");
    private final By cartIcon         = By.cssSelector("[data-test='shopping-cart-link']");
    private final By productNames     = By.cssSelector("[data-test='inventory-item-name']");
    private final By productPrices    = By.cssSelector("[data-test='inventory-item-price']");

    private By addToCartByName(String productName) {
        return By.xpath("//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button[contains(@data-test, 'add-to-cart')]");
    }

    private By removeByName(String productName) {
        return By.xpath("//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button[contains(@data-test, 'remove')]");
    }

    public boolean isInventoryPageLoaded() {
        boolean loaded = isDisplayed(inventoryTitle) || isDisplayed(sortDropdown) || !findAll(productNames).isEmpty();
        logger.info("Inventory page loaded: {}", loaded);
        return loaded;
    }

    public String getPageTitle() {
        return getText(inventoryTitle);
    }

    public InventoryPage selectSortOption(String optionText) {
        logger.info("Selecting sort option: {}", optionText);
        click(sortDropdown);
        By option = By.xpath("//option[text()='" + optionText + "']");
        click(option);
        wait.until(driver -> !findAll(productNames).isEmpty());
        logger.info("Sort option selected: {}", optionText);
        return this;
    }

    public String getFirstProductName() {
        List<WebElement> names = findAll(productNames);
        if (names.isEmpty()) {
            logger.warn("No products found on inventory page");
            return "";
        }
        String name = names.get(0).getText();
        logger.info("First product name: {}", name);
        return name;
    }

    public String getFirstProductPrice() {
        List<WebElement> prices = findAll(productPrices);
        if (prices.isEmpty()) {
            logger.warn("No prices found on inventory page");
            return "";
        }
        String price = prices.get(0).getText();
        logger.info("First product price: {}", price);
        return price;
    }

    public List<String> getAllProductNames() {
        List<String> names = findAll(productNames).stream().map(WebElement::getText).toList();
        logger.debug("All product names: {}", names);
        return names;
    }

    public List<String> getAllProductPrices() {
        List<String> prices = findAll(productPrices).stream().map(WebElement::getText).toList();
        logger.debug("All product prices: {}", prices);
        return prices;
    }

    public int getProductCount() {
        return findAll(productNames).size();
    }

    public InventoryPage addProductToCart(String productName) {
        logger.info("Adding '{}' to cart", productName);
        click(addToCartByName(productName));
        return this;
    }

    public InventoryPage removeProductFromCart(String productName) {
        logger.info("Removing '{}' from inventory view", productName);
        click(removeByName(productName));
        return this;
    }

    public CartPage openCart() {
        logger.info("Opening cart");
        click(cartIcon);
        return new CartPage();
    }

    public String getCartBadgeCount() {
        try {
            return getText(cartBadge);
        } catch (Exception e) {
            logger.warn("Cart badge not visible");
            return "";
        }
    }

    public boolean isCartBadgeDisplayed() {
        return isDisplayed(cartBadge);
    }
}
