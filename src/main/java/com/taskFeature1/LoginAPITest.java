package com.taskFeature1;

import com.google.gson.Gson;

import static io.restassured.RestAssured.*;

public class LoginAPITest {
    public static void main(String[] args) {
        LoginPayload loginPayload = new LoginPayload("iamfd", "password");
       // baseURI = "https://reqres.in/api";
       LoginResponse loginResponse = given()
               .baseUri("http://64.227.160.186:9000/v1/")
                .log().all()
                .header("Content-Type", "application/json")
                .body(convertToJson(loginPayload))
       .when()
                .post("/login")
                .as(LoginResponse.class);

       System.out.println("Login Response: " + loginResponse);
       System.out.println("Token: " + loginResponse.getData().getToken());
       System.out.println("Message: " + loginResponse.getMessage());
    }

    public static String convertToJson(Object src) {
        // Implement the logic to convert the LoginPayload object to JSON
        // You can use a library like Jackson or Gson for this purpose
        Gson gson = new Gson();
        String jsonData = gson.toJson(src);
        return jsonData;
    }
}
