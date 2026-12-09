package tests;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class UserAuthenticationTest {

    @Test
    public void shouldAuthenticateAdminUser() {
        String requestBody = "{\"email\":\"admin@practicesoftwaretesting.com\",\"password\":\"welcome01\"}";

        given()
                .baseUri("https://api.practicesoftwaretesting.com")
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/users/login")
                .then()
                .statusCode(200);
    }
}
