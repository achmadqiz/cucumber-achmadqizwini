package com.achmadqizwini.cucumber.pages;

import com.achmadqizwini.cucumber.core.ConfigReader;
import com.achmadqizwini.cucumber.core.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.List;

/**
 * Base Page Object with reusable Selenium methods.
 * Implements Collection List<WebElement> for element management.
 */
public abstract class BasePage {

    protected final Logger logger = LoggerFactory.getLogger(getClass());
    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final WebDriverWait shortWait;

    public BasePage() {
        this.driver    = DriverManager.getDriver();
        this.wait      = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("standard.wait")));
        this.shortWait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("short.wait")));
    }

    /**
     * Navigate to a specific URL.
     */
    protected void navigateTo(String url) {
        driver.get(url);
        logger.info("Navigated to: {}", url);
    }

    /**
     * Click on an element after waiting for it to be clickable.
     */
    protected void click(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
        logger.debug("Clicked element: {}", locator);
    }

    /**
     * Type text into an input field after clearing it.
     */
    protected void typeText(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
        logger.debug("Typed '{}' into element: {}", text, locator);
    }

    /**
     * Get text from an element.
     */
    protected String getText(By locator) {
        try {
            return shortWait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
        } catch (Exception e) {
            logger.warn("Element not found for getText: {}", locator);
            return "";
        }
    }

    /**
     * Check if element is displayed.
     */
    protected boolean isDisplayed(By locator) {
        try {
            shortWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Check if element is present in DOM (not necessarily visible).
     */
    protected boolean isPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    /**
     * Find all elements matching the locator.
     * Returns List<WebElement> collection.
     */
    protected List<WebElement> findAll(By locator) {
        return driver.findElements(locator);
    }

    /**
     * Find single element with explicit wait.
     */
    protected WebElement findElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Wait for element to be visible.
     */
    protected void waitForVisibility(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Get current page URL.
     */
    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Get page title.
     */
    protected String getPageTitle() {
        return driver.getTitle();
    }
}
