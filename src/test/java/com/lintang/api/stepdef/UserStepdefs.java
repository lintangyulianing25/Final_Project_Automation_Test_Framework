package com.lintang.api.stepdef;

import com.lintang.api.requests.UserRequest;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.junit.Assert;

public class UserStepdefs {

    Response response;
    String userId;

    @Given("user API is available")
    public void userAPIIsAvailable() {
    }

    @When("user requests user by ID {string}")
    public void userRequestsUserByID(String id) {
        response = UserRequest.getUserById(id);
    }

    @Then("API response status code should be {int}")
    public void apiResponseStatusCodeShouldBe(int statusCode) {
        Assert.assertEquals(statusCode, response.getStatusCode());
    }

    @Then("response should contain user ID {string}")
    public void responseShouldContainUserID(String expectedId) {
        String actualId = response.then().extract().path("id");

        Assert.assertEquals(expectedId, actualId);
    }

    @When("user creates a new user")
    public void userCreatesANewUser() {
        response = UserRequest.createUser();
        userId = response.then().extract().path("id");
    }

    @When("user updates the created user")
    public void userUpdatesTheCreatedUser() {
        response = UserRequest.updateUser(userId);
    }

    @When("user deletes the created user")
    public void userDeletesTheCreatedUser() {
        response = UserRequest.deleteUser(userId);
    }

    @And("response should contain first name {string}")
    public void responseShouldContainFirstName(String expectedName) {
        Assert.assertEquals(expectedName,
                response.then().extract().path("firstName"));
    }

    @And("response should contain last name {string}")
    public void responseShouldContainLastName(String expectedName) {
        Assert.assertEquals(expectedName,
                response.then().extract().path("lastName"));
    }

    @And("response should contain a valid email")
    public void responseShouldContainAValidEmail() {
        String email = response.then().extract().path("email");

        Assert.assertNotNull(email);
        Assert.assertTrue(email.contains("@"));
    }

    @And("response should contain updated first name {string}")
    public void responseShouldContainUpdatedFirstName(String expectedName) {
        String actualName = response.then().extract().path("firstName");

        Assert.assertEquals(expectedName, actualName);
    }

    @And("response should contain deleted user ID")
    public void responseShouldContainDeletedUserID() {
        String deletedId = response.then().extract().path("id");

        Assert.assertEquals(userId, deletedId);
    }
}
