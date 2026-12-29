package clients;

import io.restassured.response.Response;
import specs.Specs;
import utils.SchemaValidator;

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

    private void checkExpectedStatusInResponse(Response response, int expectedStatus) {
        response.then().spec(Specs.expectedStatusCode(expectedStatus));
    }

    private <T> T extractAs(Response response, Class<T> responseClass) {
        return response.then().extract().as(responseClass);
    }

    public <T> T getCurrentUserInfo(String sessionToken, int expectedStatus,
                                    String schemaPath, Class<T> responseClass) {
        Response response = getCurrentUser(sessionToken);

        checkExpectedStatusInResponse(response, expectedStatus);
        SchemaValidator.validate(response, schemaPath);

        return extractAs(response, responseClass);
    }


    public <T> T getCurrentUserInfoWithoutSessionToken(int expectedStatus, Class<T> responseClass) {
        Response response = getCurrentUserWithoutToken();
        checkExpectedStatusInResponse(response, expectedStatus);
        return extractAs(response, responseClass);
    }
}