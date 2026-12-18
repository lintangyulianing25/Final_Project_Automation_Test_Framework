package com.lintang.api.stepdef;

import com.lintang.api.requests.TagRequest;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.junit.Assert;

public class TagsStepdefs {

    Response response;

    @When("user requests list of tags")
    public void userRequestsListOfTags() {
        response = TagRequest.getAllTags();
    }

    @Then("API tags response status code should be {int}")
    public void apiTagsResponseStatusCodeShouldBe(int statusCode) {
        Assert.assertEquals(statusCode, response.getStatusCode());
    }
}
