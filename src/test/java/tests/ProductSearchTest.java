package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.HomePage;
import pages.ProductPage;

public class ProductSearchTest extends BaseTest {

    @Test
    public void testProductSearch() {
        driver.get("https://automationexercise.com/");
        HomePage homePage = new HomePage(driver);
        homePage.clickOnProducts();

        ProductPage productPage = new ProductPage(driver);
        productPage.searchProduct("Dress");
        Assertions.assertTrue(productPage.isProductFound(), "Product search did not return results!");
    }
}