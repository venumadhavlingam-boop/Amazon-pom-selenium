package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductsPage extends BasePage {

    public ProductsPage() {
        super();
    }

    @FindBy (xpath = "//div[@data-index='3']")
    public WebElement firstProduct;

    @FindBy (id = "a-autoid-3")
    public WebElement addToCartButton;

    @FindBy (id = "nav-cart")
    public WebElement goToCartButton;

}