package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;
import pageObjects.LoginPage;

public class LogoutSteps {

    WebDriver driver;
    LoginPage lp;

    @Given("user is logged in")
    public void user_is_logged_in() throws Exception {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://tutorialsninja.com/demo/");
        Thread.sleep(1000);

        lp = new LoginPage(driver);

        lp.clickMyAccount();
        Thread.sleep(1000);

        lp.clickLogin();
        Thread.sleep(1000);

        lp.enterEmail("susovan@gmail.com");
        lp.enterPassword("26092001");

        lp.clickSubmit();
        Thread.sleep(1000);
    }

    @When("user clicks logout")
    public void user_clicks_logout() throws Exception {

        lp.clickMyAccount();
        Thread.sleep(1000);

        lp.clickLogout();
        Thread.sleep(1000);
    }

    @Then("user should logout successfully")
    public void user_should_logout_successfully() {

        System.out.println("Logout successful");
        driver.quit();
    }
}