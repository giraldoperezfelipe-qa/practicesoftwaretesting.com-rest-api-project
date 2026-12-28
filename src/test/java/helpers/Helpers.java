package helpers;

import clients.AuthClient;
import models.User;
import models.responses.login.LoginResponse;

public class Helpers {
    public static LoginResponse doLogin(AuthClient authClient, User user, int expectedStatus) {
        return authClient.loginExpecting(
                user.email(),
                user.password(),
                expectedStatus,
                LoginResponse.class
        );
    }
}
