package clients;

import io.restassured.response.Response;
import specs.Specs;

import static constants.Constants.USER_PATH;
import static constants.Constants.ME_PATH;
import static io.restassured.RestAssured.given;

public class AccountClient {
    public Response getUserInfo(String sessionToken) {
        return given()
                .spec(Specs.base())
                .spec(Specs.authenticated(sessionToken))
                .when()
                .get(USER_PATH + ME_PATH);
    }

    public Response attemptToGetUserInfoWithoutAuthToken() {
        return given()
                .spec(Specs.base())
                .when()
                .get(USER_PATH + ME_PATH);
    }

    public <T> T expectedUserInfoResponse
            (String sessionToken, int expectedStatus, Class<T> responseClass) {
        return getUserInfo(sessionToken)
                .then()
                .spec(Specs.expectedStatusCode(expectedStatus))
                .extract()
                .as(responseClass);
    }

    public <T> T expectedFailedUserInfoResponse
            (int expectedStatus, Class<T> responseClass) {
        return attemptToGetUserInfoWithoutAuthToken()
                .then()
                .spec(Specs.expectedStatusCode(expectedStatus))
                .extract()
                .as(responseClass);
    }
}
