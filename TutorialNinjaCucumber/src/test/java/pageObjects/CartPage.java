package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver)
    {
        this.driver = driver;
    }

    By searchBox = By.name("search");
    By searchBtn = By.xpath("//button[@class='btn btn-default btn-lg']");
    By addToCart = By.xpath("(//span[text()='Add to Cart'])[1]");

    public void searchProduct(String product)
    {
        driver.findElement(searchBox).sendKeys(product);
    }

    public void clickSearch()
    {
        driver.findElement(searchBtn).click();
    }

    public void clickAddToCart()
    {
        driver.findElement(addToCart).click();
    }
}