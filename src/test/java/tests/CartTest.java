package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.HomePage;
import pages.ProductPage;
import pages.CartPage;

public class CartTest extends BaseTest {

    @Test
    public void testAddProductToCart() {
        driver.get("https://automationexercise.com/");
        HomePage homePage = new HomePage(driver);
        homePage.clickOnProducts();

        ProductPage productPage = new ProductPage(driver);
        productPage.searchProduct("Dress");
        productPage.addFirstProductToCartAndGoToCart();

        CartPage cartPage = new CartPage(driver);
        // Use a partial or case-insensitive match, as cart may show full product names
        Assertions.assertTrue(cartPage.isProductInCart("Dress"), "Product not found in cart!");
    }
}