package com.lintang.web.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static org.junit.Assert.assertEquals;

public class RegisPage {

    WebDriver driver;

    By signupMenu = By.id("signin2");
    By usernameInputText = By.id("sign-username");
    By passwordInputText = By.id("sign-password");
    By signupButton = By.xpath("//*[@id=\"signInModal\"]/div/div/div[3]/button[2]");

    public RegisPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToDemoblazePage() {
        driver.get("https://www.demoblaze.com/");
    }

    public void clickSignupMenu() {
        driver.findElement(signupMenu).click();
    }

    public void inputSignupUsername(String username) {
        driver.findElement(usernameInputText).sendKeys(username);
    }

    public void inputSignupPassword(String password) {
        driver.findElement(passwordInputText).sendKeys(password);
    }

    public void clickSignupButton() {
        driver.findElement(signupButton).click();
    }

    public void validateRegisterMessage(String expectedMessage) {
        String actualMessage = driver.switchTo().alert().getText();
        driver.switchTo().alert().accept();

        assertEquals(expectedMessage, actualMessage);
    }
}
