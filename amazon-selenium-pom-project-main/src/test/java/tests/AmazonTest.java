package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import pages.ProductsPage;
import pages.CartPage;
import pages.HomePage;
import utilities.Driver;

import java.time.Duration;

import static org.testng.Assert.assertTrue;

public class AmazonTest extends BaseTest {

    HomePage homePage = new HomePage();
    ProductsPage productsPage = new ProductsPage();
    CartPage cartPage = new CartPage();

    @Test
    public void testScenario() throws InterruptedException {

        //Go to the h page.
        Driver.getDriver().get("https://www.amazon.in/");
        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("nav-logo-sprites")));

        homePage.searchBox.sendKeys("Mobiles");

        //Click the "Search" button on the homepage.
        homePage.searchButton.click();
        wait.until(ExpectedConditions.visibilityOf(productsPage.firstProduct));

        //Click on the first product on the products page.
        productsPage.firstProduct.click();

        //Click the "Add to Cart" button on the product page.
        productsPage.addToCartButton.click();

        //Click the "Go to Cart" button on the product page.
        productsPage.goToCartButton.click();

        //Click the "Delete" button to remove the product in the shopping cart page.
        cartPage.deleteButton.click();

        productsPage.goToCartButton.click();


        //Check for the text "Your Amazon cart is empty." on the shopping cart page.
        assertTrue(cartPage.emptyCartMessage.isDisplayed());
    }

}