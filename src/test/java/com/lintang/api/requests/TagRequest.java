package com.lintang.api.requests;

import com.lintang.api.utilities.APIConfig;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class TagRequest {

    public static Response getAllTags() {

        return given()
                .header("app-id", APIConfig.APP_ID)
                .when()
                .get(APIConfig.BASE_URL + "/tag");
    }
}
