package clients;

import io.restassured.response.Response;
import models.requests.login.LoginRequest;
import specs.Specs;

import static constants.Constants.USER_PATH;
import static constants.Constants.LOGIN_PATH;
import static io.restassured.RestAssured.given;

public class AuthClient {
    public Response login(Object email, String password) {
        return given()
                .spec(Specs.base())
                .body(new LoginRequest(email, password))
                .when()
                .post(USER_PATH + LOGIN_PATH);
    }

    //Implement method returning wildcard class, to map response body as 'valid login' or 'failed login'
    public <T> T loginExpecting(Object email, String password,
                                int expectedStatus, Class<T> responseClass) {
        return login(email, password)
                .then()
                .spec(Specs.expectedStatusCode(expectedStatus))
                .extract()
                .as(responseClass);
    }
}
