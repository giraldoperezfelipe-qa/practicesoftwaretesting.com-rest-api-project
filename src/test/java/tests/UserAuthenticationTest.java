package tests;

import models.requests.LoginRequest;
import models.User;
import models.responses.ErrorLoginResponse;
import models.responses.LoginResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import specs.Specs;
import testdata.models.invalidloginscenarios.InvalidLoginScenario;

import static assertions.Assertions.assertEqualsValue;
import static assertions.Assertions.assertMatchesRegex;
import static constants.Constants.*;
import static io.restassured.RestAssured.given;

public class UserAuthenticationTest {
    //Implement method returning wildcard class, to map response body as 'valid login' or 'failed login'
    public <T> T loginOrAttemptToAndRetrieveResponse
    (Object email, String password, int expectedStatusCode, Class<T> responseClass) {
        return given()
                .spec(Specs.base())
                .body(new LoginRequest(email, password))
                .when()
                .post(USER_LOGIN_API_PATH)
                .then()
                .spec(Specs.expectedStatusCode(expectedStatusCode))
                .extract()
                .as(responseClass);
    }

    @DisplayName("Login as: ")
    @ParameterizedTest(name = "{0}")
    //Receive the test data from the data provider
    @MethodSource(USERS_TO_LOGIN_DATA_PROVIDERS_PATH + "getUsersToTest")
    public void shouldAuthenticateAsAdminAndCustomer(User user) {
        LoginResponse loginResponse =
                loginOrAttemptToAndRetrieveResponse(
                        user.email(),
                        user.password(),
                        200,
                        LoginResponse.class
                );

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

    @DisplayName("Invalid scenario: ")
    @ParameterizedTest(name = "{0}")
    @MethodSource({
            INVALID_FORM_LOGIN_DATA_PROVIDERS_PATH + "onlyEmailScenarios",
            INVALID_FORM_LOGIN_DATA_PROVIDERS_PATH + "onlyPasswordScenarios",
            INVALID_FORM_LOGIN_DATA_PROVIDERS_PATH + "sharedScenarios"
    })
    public void mustNotAuthenticateWithInvalidCredentials(InvalidLoginScenario invalidLoginScenario) {
        ErrorLoginResponse errorLoginResponse =
                loginOrAttemptToAndRetrieveResponse(
                        invalidLoginScenario.email,
                        invalidLoginScenario.password,
                        invalidLoginScenario.responseCode,
                        ErrorLoginResponse.class
                );

        assertEqualsValue(
                invalidLoginScenario.error,
                errorLoginResponse.getError(),
                () -> LOGIN_ERROR_IS_NOT_MATCHING + errorLoginResponse.getError()
        );
    }
}