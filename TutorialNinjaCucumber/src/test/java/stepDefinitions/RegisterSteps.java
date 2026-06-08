package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;
import pageObjects.RegisterPage;

public class RegisterSteps {

    WebDriver driver;
    RegisterPage rp;

    @Given("user navigates to register page")
    public void user_navigates_to_register_page() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://tutorialsninja.com/demo/");

        rp = new RegisterPage(driver);

        rp.clickMyAccount();
        rp.clickRegister();
    }

    @When("user enters registration details")
    public void user_enters_registration_details() throws Exception {

        rp.enterFirstName("Susovan");
        Thread.sleep(2000);
        rp.enterLastName("Maji");
        Thread.sleep(2000);
        String email = "susovan" + System.currentTimeMillis() + "@gmail.com";
        rp.enterEmail(email);
        Thread.sleep(2000);
        rp.enterTelephone("8637395788");
        Thread.sleep(2000);
        rp.enterPassword("12345");
        Thread.sleep(2000);
        rp.enterConfirmPassword("12345");
        Thread.sleep(2000);
    }

    @When("clicks on continue button")
    public void clicks_on_continue_button()throws Exception {

        rp.clickCheckbox();
        Thread.sleep(2000);
        rp.clickContinue();
        Thread.sleep(2000);
    }

    @Then("account should be created successfully")
    public void account_should_be_created_successfully() {

        System.out.println("Registration Successful");
        driver.quit();
    }
}