package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;
import pageObjects.CartPage;

public class CartSteps {

    WebDriver driver;
    CartPage cp;

    @Given("user searches a product")
    public void user_searches_a_product()throws Exception {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://tutorialsninja.com/demo/");
        Thread.sleep(2000);

        cp = new CartPage(driver);

        cp.searchProduct("iPhone");
        Thread.sleep(2000);
        cp.clickSearch();
        Thread.sleep(2000);
    }

    @When("user clicks on add to cart")
    public void user_clicks_on_add_to_cart()throws Exception {

        cp.clickAddToCart();
        Thread.sleep(2000);
    }

    @Then("product should add successfully")
    public void product_should_add_successfully() {

        System.out.println("Product Added Successfully");
        driver.quit();
    }
}