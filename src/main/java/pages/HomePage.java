package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(linkText = "Signup / Login")
    private WebElement signupLoginLink;

    @FindBy(xpath = "//a[contains(text(),'Products')]")
    private WebElement productsLink;

    @FindBy(xpath = "//a[contains(text(),'Cart')]")
    private WebElement cartLink;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickSignupLogin() {
        signupLoginLink.click();
    }

    public void clickOnProducts() {
        productsLink.click();
    }

    public void clickOnCart() {
        cartLink.click();
    }
}