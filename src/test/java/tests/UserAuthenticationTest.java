package tests;

import clients.AccountClient;
import clients.AuthClient;
import models.User;
import models.responses.account.AccountDetailsError;
import models.responses.account.AccountDetailsResponse;
import models.responses.general.ErrorResponse;
import models.responses.login.LoginResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import testdata.models.invalidloginscenarios.InvalidLoginScenario;

import static assertions.Assertions.assertEqualsValue;
import static constants.Constants.*;
import static helpers.Helpers.doLogin;
import static org.hamcrest.MatcherAssert.assertThat;
import static custommatchers.LoginResponseMatcher.isValidLogin;

public class UserAuthenticationTest {
    private AuthClient authClient;
    private AccountClient accountClient;

    @BeforeEach
    void initPages() {
        authClient = new AuthClient();
        accountClient = new AccountClient();
    }

    @DisplayName("Each user must be able to login: ")
    @ParameterizedTest(name = "{0}")
    //Receive the test data from the data provider
    @MethodSource(USERS_TO_LOGIN_DATA_PROVIDERS_PATH + "getUsersToTest")
    public void shouldAuthenticateAsAdminAndCustomer(User user) {
        LoginResponse loginResponse =
                doLogin(authClient, user, 200, LOGIN_RESPONSE_SCHEMA_PATH);

        assertThat(loginResponse, isValidLogin());
    }

    @DisplayName("Login invalid scenario: ")
    @ParameterizedTest(name = "{0}")
    @MethodSource({
            INVALID_FORM_LOGIN_DATA_PROVIDERS_PATH + "onlyEmailScenarios",
            INVALID_FORM_LOGIN_DATA_PROVIDERS_PATH + "onlyPasswordScenarios",
            INVALID_FORM_LOGIN_DATA_PROVIDERS_PATH + "sharedScenarios"
    })
    public void mustNotAuthenticateWithInvalidCredentials(InvalidLoginScenario invalidLoginScenario) {
        ErrorResponse errorResponse =
                authClient.loginExpecting(
                        invalidLoginScenario.email,
                        invalidLoginScenario.password,
                        invalidLoginScenario.responseCode,
                        "",
                        ErrorResponse.class
                );

        assertEqualsValue(
                invalidLoginScenario.error,
                errorResponse.getError(),
                () -> LOGIN_ERROR_IS_NOT_MATCHING_ERROR + errorResponse.getError()
        );
    }

    @DisplayName("Each user must be able to logout: ")
    @ParameterizedTest(name = "{0}")
    @MethodSource(USERS_TO_LOGIN_DATA_PROVIDERS_PATH + "getUsersToTest")
    public void adminOrCustomerMustBeAbleToLogout(User user) {
        LoginResponse loginResponse =
                doLogin(authClient, user, 200, LOGIN_RESPONSE_SCHEMA_PATH);

        accountClient.getCurrentUserInfo(
                loginResponse.getAccessToken(),
                200,
                ACCOUNT_SCHEMA_PATH,
                AccountDetailsResponse.class
        );

        //For this demo project, logout means dropping the session token and retrieving
        //the account info without it
        AccountDetailsError accountDetailsError =
                accountClient.getCurrentUserInfoWithoutSessionToken(401, AccountDetailsError.class);

        assertEqualsValue(
                UNAUTHORIZED,
                accountDetailsError.getMessage(),
                () -> ACCOUNT_INFO_ERROR_DOES_NOT_MATCH + accountDetailsError.getMessage()
        );
    }
}