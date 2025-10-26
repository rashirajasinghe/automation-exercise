package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.HomePage;
import pages.RegisterPage;

public class RegistrationTest extends BaseTest {

    @Test
    public void testFullRegistration() {
        driver.get("https://automationexercise.com/");
        HomePage homePage = new HomePage(driver);
        homePage.clickSignupLogin();

        RegisterPage registerPage = new RegisterPage(driver);
        String email = "testuser" + System.currentTimeMillis() + "@example.com";
        registerPage.signupStep("Test User", email);

        registerPage.fillAccountInfo("Password123", "1", "1", "2000", true, true);
        registerPage.fillAddressInfo(
                "Test", "User", "TestCompany", "123 Main St", "Apt 4", "Canada", "Ontario", "Toronto", "M1A1A1", "1234567890"
        );
        registerPage.clickCreateAccount();

        Assertions.assertTrue(registerPage.isAccountCreated(), "Account was not created successfully!");
    }
}