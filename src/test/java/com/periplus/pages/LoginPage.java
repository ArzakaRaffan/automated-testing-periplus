package com.periplus.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By emailField = By.name("email");
    private final By passwordField = By.name("password");
    private final By submitButton = By.id("button-login");

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void login(String email, String password) {
        driver.get("https://www.periplus.com/account/Login");

        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
        emailInput.clear();
        emailInput.sendKeys(email);

        // Small delay to mimic human typing
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
        }

        driver.findElement(passwordField).sendKeys(password);

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
        }

        driver.findElement(submitButton).click();

        // Wait for username in header
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("nav-signin-text")));
    }
}