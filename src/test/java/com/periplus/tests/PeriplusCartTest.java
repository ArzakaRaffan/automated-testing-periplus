package com.periplus.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.periplus.pages.CartPage;
import com.periplus.pages.LoginPage;
import com.periplus.pages.SearchPage;

public class PeriplusCartTest extends BaseTest {

    private LoginPage loginPage;
    private SearchPage searchPage;
    private CartPage cartPage;

    private static final String SEARCH_KEYWORD = "Atomic Habits";
    private String addedProductTitle;

    @BeforeClass
    public void initPages() {
        loginPage  = new LoginPage(driver, wait);
        searchPage = new SearchPage(driver, wait);
        cartPage   = new CartPage(driver, wait);
    }

    @Test(priority = 1, description = "TC-CART-000 | Login with valid credentials")
    public void testLogin() {
        loginPage.login(TEST_EMAIL, TEST_PASSWORD);
    }

    @Test(
        priority = 2,
        dependsOnMethods = "testLogin",
        description = "TC-CART-001 | Search for a product and add it to the cart"
    )
    public void testSearchAndAddToCart() {
        addedProductTitle = searchPage.searchAndOpenFirstProduct(SEARCH_KEYWORD);
        log.info("Opened product: " + addedProductTitle);
        searchPage.addToCart();
    }

    @Test(
        priority = 3,
        dependsOnMethods = "testSearchAndAddToCart",
        description = "TC-CART-001 | Verify product is present in cart"
    )
    public void testVerifyProductInCart() {
        cartPage.goToCart();

        int count = cartPage.getCartItemCount();
        Assert.assertTrue(count >= 1,
            "FAIL — Expected at least 1 item in cart, found: " + count);

        boolean found = cartPage.cartContainsProduct(SEARCH_KEYWORD);
        Assert.assertTrue(found,
            "FAIL — '" + SEARCH_KEYWORD + "' not found in cart.");

        log.info("PASS — Cart badge: " + cartPage.getCartBadgeCount());
    }
}