package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.*;
import pageObjects.LoginPage;

public class LoginSteps {

    WebDriver driver;
    LoginPage lp;

    @Given("user opens browser")
    public void user_opens_browser()throws Exception {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        Thread.sleep(2000);
    }

    @Given("user enters application url")
    public void user_enters_application_url()throws Exception {

        driver.get("https://tutorialsninja.com/demo/");
        Thread.sleep(2000);
        lp = new LoginPage(driver);
    }

    @When("user enters {string} and {string}")
    public void user_enters_and(String email, String password) throws Exception {

        lp.clickMyAccount();
        Thread.sleep(1000);

        lp.clickLogin();
        Thread.sleep(1000);

        lp.enterEmail(email);
        Thread.sleep(1000);

        lp.enterPassword(password);
        Thread.sleep(1000);
    }

    @When("clicks on login button")
    public void clicks_on_login_button()throws Exception {

        lp.clickSubmit();
        Thread.sleep(2000);
    }

    @Then("user should login successfully")
    public void user_should_login_successfully() {

        System.out.println("Login Successful");
        driver.quit();
    }
}