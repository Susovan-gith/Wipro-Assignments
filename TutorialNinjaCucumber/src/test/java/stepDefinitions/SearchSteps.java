package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;
import pageObjects.SearchPage;

public class SearchSteps {

    WebDriver driver;
    SearchPage sp;

    @Given("user opens search page")
    public void user_opens_search_page() throws Exception{

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://tutorialsninja.com/demo/");
        Thread.sleep(2000);
        sp = new SearchPage(driver);
    }

    @When("user enters product name")
    public void user_enters_product_name()throws Exception {

        sp.enterProduct("iPhone");
        Thread.sleep(2000);
    }

    @When("clicks on search button")
    public void clicks_on_search_button()throws Exception {

        sp.clickSearch();
        Thread.sleep(2000);
    }

    @Then("product should display successfully")
    public void product_should_display_successfully() {

        System.out.println("Product Displayed");
        driver.quit();
    }
}