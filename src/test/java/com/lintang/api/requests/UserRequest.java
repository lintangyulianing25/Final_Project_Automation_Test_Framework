package com.lintang.api.requests;

import io.restassured.response.Response;
import org.json.JSONObject;
import com.lintang.api.utilities.APIConfig;

import java.util.UUID;

import static io.restassured.RestAssured.given;


public class UserRequest {


    public static Response getUserById(String id) {

        return given()
                .header("app-id", APIConfig.APP_ID)
                .when()
                .get(APIConfig.BASE_URL + "/user/" + id);
    }

    public static Response createUser() {

        String email = "lintang" + UUID.randomUUID()
                .toString().substring(0, 8) + "@example.com";

        JSONObject requestBody = new JSONObject();

        requestBody.put("firstName", "Lintang");
        requestBody.put("lastName", "QA");
        requestBody.put("email", email);

        return given()
                .header("app-id", APIConfig.APP_ID)
                .header("Content-Type", "application/json")
                .body(requestBody.toString())
                .when()
                .post(APIConfig.BASE_URL + "/user/create");
    }

    public static Response updateUser(String id) {

        JSONObject requestBody = new JSONObject();

        requestBody.put("firstName", "Lintangtys");

        return given()
                .header("app-id", APIConfig.APP_ID)
                .header("Content-Type", "application/json")
                .body(requestBody.toString())
                .when()
                .put(APIConfig.BASE_URL + "/user/" + id);
    }

    public static Response deleteUser(String id) {

        return given()
                .header("app-id", APIConfig.APP_ID)
                .when()
                .delete(APIConfig.BASE_URL + "/user/" + id);
    }
}
