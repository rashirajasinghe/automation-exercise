package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends BasePage {

    @FindBy(css = ".cart_description .product-name")
    private List<WebElement> cartProductNames;

    @FindBy(xpath = "//a[@class='cart_quantity_delete']")
    private List<WebElement> removeButtons;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductInCart(String productName) {
        return cartProductNames.stream().anyMatch(el -> el.getText().contains(productName));
    }

    public void removeAllProducts() {
        for (WebElement btn : removeButtons) {
            btn.click();
        }
    }
}