package com.lintang.web.stepdef;

import com.lintang.BaseTest;
import com.lintang.web.page.HomePage;
import com.lintang.web.page.RegisPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.UUID;

import static org.junit.Assert.assertEquals;

public class RegisStepdefs extends BaseTest {

    protected RegisPage regisPage;

    @Given("user is on demoblaze page for register")
    public void userIsOnDemoblazePageForRegister() {
        regisPage = new RegisPage(driver);
        regisPage.goToDemoblazePage();
    }

    @When("user click signup menu")
    public void userClickSignupMenu() throws InterruptedException {
        regisPage.clickSignupMenu();

        Thread.sleep(2000);
    }

    @And("user input register username with {string}")
    public void userInputSignupUsernameWith(String username) {
        String uniqueUsername = username;

        if (!username.isEmpty() && !username.equals("lintang11")) {
            uniqueUsername = username + UUID.randomUUID().toString().substring(0, 8);
        }

        regisPage.inputSignupUsername(uniqueUsername);
    }

    @And("user input register password with {string}")
    public void userInputSignupPasswordWith(String password) {
        regisPage.inputSignupPassword(password);
    }

    @And("user click signup button")
    public void userClickSignupButton() throws InterruptedException {
        regisPage.clickSignupButton();

        Thread.sleep(2000);
    }

    @Then("user able to see register success message {string}")
    public void userAbleToSeeRegisterSuccessMessage(String errorMessage) {
        assertEquals(errorMessage, driver.switchTo().alert().getText());
        driver.switchTo().alert().accept();
    }
}
