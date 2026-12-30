package helpers;

import clients.AuthClient;
import models.User;
import models.responses.login.LoginResponse;

public class Helpers {
    public static LoginResponse doLogin
            (AuthClient authClient, User user, int expectedStatus, String schemaPath) {
        return authClient.loginExpecting(
                user.email(),
                user.password(),
                expectedStatus,
                schemaPath,
                LoginResponse.class
        );
    }
}
