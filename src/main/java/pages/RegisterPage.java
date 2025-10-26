package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {

    @FindBy(name = "name")
    private WebElement nameInput;

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    private WebElement emailInput;

    @FindBy(xpath = "//button[@data-qa='signup-button']")
    private WebElement signupButton;

    // Account Info
    @FindBy(id = "id_gender1")
    private WebElement mrRadioBtn;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "days")
    private WebElement daysDropdown;

    @FindBy(id = "months")
    private WebElement monthsDropdown;

    @FindBy(id = "years")
    private WebElement yearsDropdown;

    @FindBy(id = "newsletter")
    private WebElement newsletterCheckbox;

    @FindBy(id = "optin")
    private WebElement offersCheckbox;

    // Address Info
    @FindBy(id = "first_name")
    private WebElement firstNameInput;

    @FindBy(id = "last_name")
    private WebElement lastNameInput;

    @FindBy(id = "company")
    private WebElement companyInput;

    @FindBy(id = "address1")
    private WebElement address1Input;

    @FindBy(id = "address2")
    private WebElement address2Input;

    @FindBy(id = "country")
    private WebElement countryDropdown;

    @FindBy(id = "state")
    private WebElement stateInput;

    @FindBy(id = "city")
    private WebElement cityInput;

    @FindBy(id = "zipcode")
    private WebElement zipcodeInput;

    @FindBy(id = "mobile_number")
    private WebElement mobileNumberInput;

    @FindBy(xpath = "//button[@data-qa='create-account']")
    private WebElement createAccountButton;

    @FindBy(xpath = "//b[text()='Account Created!']")
    private WebElement accountCreatedMsg;

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void signupStep(String name, String email) {
        nameInput.sendKeys(name);
        emailInput.sendKeys(email);
        // Use JavascriptExecutor to prevent ElementClickInterceptedException from ads
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", signupButton);
    }

    public void fillAccountInfo(String password, String day, String month, String year, boolean subscribeNewsletter, boolean receiveOffers) {
        mrRadioBtn.click();
        passwordInput.sendKeys(password);
        selectByValue(daysDropdown, day);
        selectByValue(monthsDropdown, month);
        selectByValue(yearsDropdown, year);
        if (subscribeNewsletter) newsletterCheckbox.click();
        if (receiveOffers) offersCheckbox.click();
    }

    public void fillAddressInfo(String firstName, String lastName, String company, String address1, String address2, String country, String state, String city, String zipcode, String mobile) {
        firstNameInput.sendKeys(firstName);
        lastNameInput.sendKeys(lastName);
        companyInput.sendKeys(company);
        address1Input.sendKeys(address1);
        address2Input.sendKeys(address2);
        selectByVisibleText(countryDropdown, country);
        stateInput.sendKeys(state);
        cityInput.sendKeys(city);
        zipcodeInput.sendKeys(zipcode);
        mobileNumberInput.sendKeys(mobile);
    }

    public void clickCreateAccount() {
        createAccountButton.click();
    }

    public boolean isAccountCreated() {
        return accountCreatedMsg.isDisplayed();
    }

    private void selectByValue(WebElement dropdown, String value) {
        new org.openqa.selenium.support.ui.Select(dropdown).selectByValue(value);
    }

    private void selectByVisibleText(WebElement dropdown, String text) {
        new org.openqa.selenium.support.ui.Select(dropdown).selectByVisibleText(text);
    }
}