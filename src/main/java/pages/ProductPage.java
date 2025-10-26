package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductPage extends BasePage {

    @FindBy(id = "search_product")
    private WebElement searchBox;

    @FindBy(id = "submit_search")
    private WebElement searchButton;

    @FindBy(css = ".features_items .productinfo.text-center")
    private List<WebElement> productResults;

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void searchProduct(String productName) {
        searchBox.clear();
        searchBox.sendKeys(productName);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", searchButton);
    }

    public boolean isProductFound() {
        return !productResults.isEmpty();
    }

    public void addFirstProductToCartAndGoToCart() {
        if (!productResults.isEmpty()) {
            WebElement addBtn = productResults.get(0)
                    .findElement(By.xpath(".//a[contains(text(),'Add to cart')]"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addBtn);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            WebElement continueShoppingBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".modal-footer .btn")));
            continueShoppingBtn.click();

            driver.get("https://automationexercise.com/view_cart");
        }
    }
}