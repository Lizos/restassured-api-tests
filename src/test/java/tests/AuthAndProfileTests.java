package tests;

import io.restassured.http.ContentType;
import models.LoginRequest;
import models.LoginResponse;
import models.UserResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class AuthAndProfileTests extends BaseTest {

    @Test
    @DisplayName("Successful login and authorized profile retrieval")
    public void authAndUserProfileFlowTest() {
        LoginRequest loginRequest = new LoginRequest("emilys", "emilyspass");

        LoginResponse loginResponse = given()
                .contentType(ContentType.JSON)
                .body(loginRequest)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .extract()
                .as(LoginResponse.class);

        assertEquals("emilys", loginResponse.getUsername());
        assertNotNull(loginResponse.getAccessToken());

        UserResponse userResponse = given()
                .header("Authorization", "Bearer " + loginResponse.getAccessToken())
                .when()
                .get("/auth/me")
                .then()
                .statusCode(200)
                .extract()
                .as(UserResponse.class);

        assertEquals("emilys", userResponse.getUsername());
        assertEquals("Emily", userResponse.getFirstName());
        assertEquals("emily.johnson@x.dummyjson.com", userResponse.getEmail());

        given()
                .when()
                .get("/auth/me")
                .then()
                .statusCode(401);
    }
}
