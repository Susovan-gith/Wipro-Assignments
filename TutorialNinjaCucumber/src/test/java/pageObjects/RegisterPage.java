package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

    WebDriver driver;

    public RegisterPage(WebDriver driver)
    {
        this.driver = driver;
    }

    By myAccount = By.xpath("//span[text()='My Account']");
    By register = By.linkText("Register");
    By firstName = By.id("input-firstname");
    By lastName = By.id("input-lastname");
    By email = By.id("input-email");
    By telephone = By.id("input-telephone");
    By password = By.id("input-password");
    By confirmPassword = By.id("input-confirm");
    By checkbox = By.name("agree");
    By continueBtn = By.xpath("//input[@value='Continue']");

    public void clickMyAccount()
    {
        driver.findElement(myAccount).click();
    }

    public void clickRegister()
    {
        driver.findElement(register).click();
    }

    public void enterFirstName(String fname)
    {
        driver.findElement(firstName).sendKeys(fname);
    }

    public void enterLastName(String lname)
    {
        driver.findElement(lastName).sendKeys(lname);
    }

    public void enterEmail(String mail)
    {
        driver.findElement(email).sendKeys(mail);
    }

    public void enterTelephone(String phone)
    {
        driver.findElement(telephone).sendKeys(phone);
    }

    public void enterPassword(String pass)
    {
        driver.findElement(password).sendKeys(pass);
    }

    public void enterConfirmPassword(String cpass)
    {
        driver.findElement(confirmPassword).sendKeys(cpass);
    }

    public void clickCheckbox()
    {
        driver.findElement(checkbox).click();
    }

    public void clickContinue()
    {
        driver.findElement(continueBtn).click();
    }
}