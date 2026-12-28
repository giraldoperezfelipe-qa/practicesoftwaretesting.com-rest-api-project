package clients;

import io.restassured.response.Response;
import specs.Specs;

import static constants.Constants.ME_PATH;
import static constants.Constants.USER_PATH;
import static io.restassured.RestAssured.given;

public class AccountClient {
    private static final String CURRENT_USER_PATH = USER_PATH + ME_PATH;

    public Response getCurrentUser(String sessionToken) {
        return given()
                .spec(Specs.authenticated(sessionToken))
                .when()
                .get(CURRENT_USER_PATH);
    }

    public Response getCurrentUserWithoutToken() {
        return given()
                .spec(Specs.base())
                .when()
                .get(CURRENT_USER_PATH);
    }

    public <T> T getCurrentUserInfo(String sessionToken, int expectedStatus, Class<T> responseClass) {
        return as(getCurrentUser(sessionToken), expectedStatus, responseClass);
    }

    public <T> T getCurrentUserInfoWithoutSessionToken(int expectedStatus, Class<T> responseClass) {
        return as(getCurrentUserWithoutToken(), expectedStatus, responseClass);
    }

    private <T> T as(Response response, int expectedStatus, Class<T> responseClass) {
        return response
                .then()
                .spec(Specs.expectedStatusCode(expectedStatus))
                .extract()
                .as(responseClass);
    }
}