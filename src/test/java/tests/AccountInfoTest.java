package tests;

import models.User;
import clients.AuthClient;
import clients.AccountClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import models.responses.account.AccountDetailsError;
import models.responses.account.AccountDetailsResponse;
import models.responses.login.LoginResponse;

import static constants.Constants.*;
import static helpers.Helpers.doLogin;
import static org.hamcrest.MatcherAssert.assertThat;
import static assertions.Assertions.assertEqualsValue;
import static custommatchers.AccountInfoMatcher.matchesUser;

public class AccountInfoTest {
    private AuthClient authClient;
    private AccountClient accountClient;

    @BeforeEach
    void initPages() {
        authClient = new AuthClient();
        accountClient = new AccountClient();
    }

    @DisplayName("No user can retrieve its info without login in: ")
    @ParameterizedTest(name = "{0}")
    @MethodSource(USERS_TO_LOGIN_DATA_PROVIDERS_PATH + "getUsersToTest")
    public void noUserCanRetrieveItsInfoWithoutLogin(User user) {
        AccountDetailsError accountDetailsError =
                accountClient.getCurrentUserInfoWithoutSessionToken(401, AccountDetailsError.class);

        assertEqualsValue(
                UNAUTHORIZED,
                accountDetailsError.getMessage(),
                () -> ACCOUNT_INFO_ERROR_DOES_NOT_MATCH + accountDetailsError.getMessage()
        );
    }

    @DisplayName("Account info retrieved must match for each logged user: ")
    @ParameterizedTest(name = "{0}")
    @MethodSource(USERS_TO_LOGIN_DATA_PROVIDERS_PATH + "getUsersToTest")
    public void accountInfoRetrievedMustMatchForEachLoggedUser(User user) {
        LoginResponse loginResponse =
                doLogin(authClient, user, 200, LOGIN_RESPONSE_SCHEMA_PATH);

        AccountDetailsResponse accountDetailsResponse =
                accountClient.getCurrentUserInfo(
                        loginResponse.getAccessToken(),
                        200,
                        ACCOUNT_SCHEMA_PATH,
                        AccountDetailsResponse.class
                );

        assertThat(accountDetailsResponse, matchesUser(user));
    }
}