package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

    public CartPage() {
        super();
    }

    @FindBy (css = "button[data-a-selector='decrement']")
    public WebElement deleteButton;

    @FindBy (xpath = "//h3[contains(., 'Your Amazon Cart is empty')]")
    public WebElement emptyCartMessage;

}