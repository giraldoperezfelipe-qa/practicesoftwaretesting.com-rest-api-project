package custommatchers;

import models.responses.login.LoginResponse;
import org.hamcrest.Description;
import org.hamcrest.TypeSafeDiagnosingMatcher;

import static constants.Constants.JWT_REGEX;
import static constants.LoginFieldsResponse.*;

public class LoginResponseMatcher extends TypeSafeDiagnosingMatcher<LoginResponse> {
    private boolean matchesCondition(String field, boolean condition, Object actual, Description mismatch) {
        if (!condition) {
            mismatch.appendText(field).appendText(" was ").appendValue(actual).appendText("; ");
        }
        return condition;
    }

    @Override
    protected boolean matchesSafely(LoginResponse response, Description mismatch) {
        String accessToken = response.getAccessToken();
        String tokenType = response.getTokenType();
        int expiresIn = response.getExpiresIn();

        return matchesCondition(
                ACCESS_TOKEN,
                accessToken != null && accessToken.matches(JWT_REGEX),
                accessToken,
                mismatch
        )
                && matchesCondition(TOKEN_TYPE, tokenType.equals("bearer"), tokenType, mismatch)
                && matchesCondition(EXPIRES_IN, expiresIn == 300, expiresIn, mismatch);
    }

    @Override
    public void describeTo(Description description) {
        description.appendText("a valid login response: JWT access token, bearer type, expiry of 300 seconds");
    }

    public static LoginResponseMatcher isValidLogin() {
        return new LoginResponseMatcher();
    }
}
