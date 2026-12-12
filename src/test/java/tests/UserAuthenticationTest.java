package tests;

import models.requests.LoginRequest;
import models.User;
import models.responses.LoginResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import specs.Specs;

import static assertions.Assertions.assertEqualsValue;
import static assertions.Assertions.assertMatchesRegex;
import static constants.Constants.*;
import static io.restassured.RestAssured.given;

public class UserAuthenticationTest {
    public LoginResponse loginAndRetrieveResponse(String email, String password) {
        return given()
                .spec(Specs.base())
                .body(new LoginRequest(email, password))
                .when()
                .post(USER_LOGIN_API_PATH)
                .then()
                .spec(Specs.expectedStatusCode(200))
                .extract().as(LoginResponse.class);
    }

    @DisplayName("Login as: ")
    @ParameterizedTest(name = "{0}")
    //Receive the test data from the data provider
    @MethodSource(USERS_TO_LOGIN_DATA_PROVIDERS_PATH + "getUsersToTest")
    public void shouldAuthenticateAdminUser(User user) {
        LoginResponse loginResponse = loginAndRetrieveResponse(user.email(), user.password());

        assertMatchesRegex(
                JWT_REGEX,
                loginResponse.getAccessToken(),
                () -> ACCESS_TOKEN_IS_NOT_A_JWT_ERROR + loginResponse.getAccessToken()
        );
        assertEqualsValue(
                "bearer",
                loginResponse.getTokenType(),
                () -> TOKEN_TYPE_IS_NOT_MATCHING_ERROR + loginResponse.getTokenType()
        );
        assertEqualsValue(
                300,
                loginResponse.getExpiresIn(),
                () -> EXPIRATION_TIME_CHANGED_ERROR + loginResponse.getExpiresIn()
        );
    }
}