package com.periplus.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cartItems     = By.cssSelector("div.row-cart-product");
    private final By cartItemNames = By.cssSelector("p.product-name a");
    private final By cartCount     = By.id("cart_total");

    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait   = wait;
    }

    public void goToCart() {
        driver.get("https://www.periplus.com/checkout/cart");
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartItems));
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public boolean cartContainsProduct(String keyword) {
        List<WebElement> names = driver.findElements(cartItemNames);
        return names.stream()
                .anyMatch(el -> el.getText().toLowerCase()
                                  .contains(keyword.toLowerCase()));
    }

    public String getCartBadgeCount() {
        return driver.findElement(cartCount).getText().trim();
    }
}