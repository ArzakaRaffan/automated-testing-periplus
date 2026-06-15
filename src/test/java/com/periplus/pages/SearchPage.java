package com.periplus.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // From actual HTML
    private final By searchInput  = By.id("filter_name_desktop");
    private final By searchButton = By.cssSelector("button.btnn");
    private final By firstResult  = By.cssSelector("div.single-product a");
    private final By productTitle = By.cssSelector("h2");
    private final By addToCartBtn = By.cssSelector("button.btn-add-to-cart");
    private final By successModal = By.cssSelector("div.notification-modal-header");

    public SearchPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait   = wait;
    }

    public String searchAndOpenFirstProduct(String keyword) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        input.clear();
        input.sendKeys(keyword);
        driver.findElement(searchButton).click();

        // Click first product in results
        WebElement first = wait.until(ExpectedConditions.elementToBeClickable(firstResult));
        first.click();

        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));
        return title.getText().trim();
    }

    public void addToCart() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
        btn.click();

        // Wait for "Success add to cart" modal to appear
        wait.until(ExpectedConditions.visibilityOfElementLocated(successModal));
    }
}