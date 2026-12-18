package com.lintang.web.stepdef;

import com.lintang.BaseTest;
import com.lintang.web.page.HomePage;
import com.lintang.web.page.LoginPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class LoginStepdefs extends BaseTest {

    protected LoginPage loginPage;

    @Given("user is on demoblaze page")
    public void userIsOnDemoblazePage() {
        loginPage = new LoginPage(driver);
        loginPage.goToDemoblazePage();
    }

    @When("user click login menu")
    public void userClickLoginMenu() throws InterruptedException{
        loginPage.clickLoginMenu();

        Thread.sleep(2000);
    }

    @And("user input username with {string}")
    public void userInputUsernameWith(String username) {
        loginPage.inputUsername(username);
    }

    @And("user input password with {string}")
    public void userInputPasswordWith(String password) {
        loginPage.inputPassword(password);
    }

    @And("user click login button")
    public void userClickLoginButton() throws InterruptedException {
        loginPage.clickLoginButton();

        Thread.sleep(2000);
    }

    @Then("user able to see error message {string}")
    public void userAbleToSeeErrorMessage(String errorMessage) {
        loginPage.validateErrorAppear(errorMessage);
    }
}
