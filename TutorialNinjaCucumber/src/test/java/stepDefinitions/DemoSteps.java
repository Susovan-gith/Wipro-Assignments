package stepDefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import hooks.Hooks;
import io.cucumber.java.Scenario;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class DemoSteps {

    WebDriver driver;
    WebDriverWait wait;
    String scenarioName;

    @Before
    public void getScenarioName(Scenario scenario) {
        scenarioName = scenario.getName();
    }

    @Given("username and password available")
    public void username_and_password_available() {

        driver = Hooks.driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
    }

    @When("click on username field and add valid user and pass")
    public void click_on_username_field_and_add_valid_user_and_pass() {

        login("susovan@gmail.com", "26092001");
        System.out.println("Valid username and valid password entered");
    }

    @When("click on username field and add valid user pass")
    public void click_on_username_field_and_add_valid_user_pass() {

        login("susovan@gmail.com", "wrongpassword");
        System.out.println("Valid username and invalid password entered");
    }

    @When("click on username and add valid user pass")
    public void click_on_username_and_add_valid_user_pass() {

        if (scenarioName.contains("invalid username and valid password")) {
            login("wronguser@gmail.com", "26092001");
            System.out.println("Invalid username and valid password entered");
        } else {
            login("wronguser@gmail.com", "wrongpassword");
            System.out.println("Invalid username and invalid password entered");
        }
    }

    public void login(String email, String password) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-email"))).clear();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-email"))).sendKeys(email);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-password"))).clear();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-password"))).sendKeys(password);

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Login']"))).click();
    }
}