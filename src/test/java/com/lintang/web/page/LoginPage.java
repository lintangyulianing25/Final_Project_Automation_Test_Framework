package com.lintang.web.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class LoginPage {

    WebDriver driver;

    By usernameInputText = new By.ByCssSelector("#logInModal input#loginusername");
    By passwordInputText = By.xpath("//*[@id=\"loginpassword\"]");
    By loginMenu = By.id("login2");
    By loginButton = By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToDemoblazePage() {
        driver.get("https://www.demoblaze.com/");
    }

    public void clickLoginMenu() {
        driver.findElement(loginMenu).click();
    }

    public void inputUsername(String username) {
        driver.findElement(usernameInputText).sendKeys(username);
    }

    public void inputPassword(String password) {
        driver.findElement(passwordInputText).sendKeys(password);
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    public void validateErrorAppear(String errorMessage) {
        String actualMessage = driver.switchTo().alert().getText();
        driver.switchTo().alert().accept();

        assertEquals(errorMessage, actualMessage);
    }
}
