package com.lintang.web.stepdef;

import com.lintang.BaseTest;
import com.lintang.web.page.HomePage;
import io.cucumber.java.en.Then;

public class HomePageStepdefs extends BaseTest {

    HomePage homePage;

    @Then("user is on homepage")
    public void userIsOnHomePage() {
        homePage = new HomePage(driver);
        homePage.validateOnHomePage();
    }
}
