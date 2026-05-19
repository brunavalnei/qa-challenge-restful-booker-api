package utils;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;

public class AuthService {

    public static String getToken() {

        String payload = """
                {
                  "username": "admin",
                  "password": "password123"
                }
                """;

        return given()
                .contentType(ContentType.JSON)
                .body(payload)
        .when()
                .post("/auth")
        .then()
                .statusCode(200)
                .extract()
                .path("token");
    }
}