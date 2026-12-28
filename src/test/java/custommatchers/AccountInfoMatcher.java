package custommatchers;

import models.User;
import models.responses.account.AccountDetailsResponse;
import org.hamcrest.Description;
import org.hamcrest.TypeSafeDiagnosingMatcher;

public class AccountInfoMatcher extends TypeSafeDiagnosingMatcher<AccountDetailsResponse> {
    private static final String USER_ROLE = "user";
    private final User expectedUser;

    private AccountInfoMatcher(User expectedUser) {
        this.expectedUser = expectedUser;
    }

    // If role is null, then is 'user' and assign it. If not, role is admin:
    // Assign the accountDetailsResponse value and move forward
    private String actualRoleOf(AccountDetailsResponse accountDetailsResponse) {
        return accountDetailsResponse.getRole() == null ? USER_ROLE : accountDetailsResponse.getRole();
    }

    private boolean matchesField(String field, String expected, String actual, Description mismatch) {
        if (expected.equals(actual)) {
            return true;
        }
        mismatch.appendText(field).appendText(" was ").appendValue(actual).appendText("; ");
        return false;
    }

    @Override
    protected boolean matchesSafely(AccountDetailsResponse accountDetailsResponse, Description mismatch) {
        String actualName =
                accountDetailsResponse.getFirstName() + " " + accountDetailsResponse.getLastName();

        boolean nameIsTheSame =
                matchesField("name", expectedUser.name(), actualName, mismatch);
        boolean roleIsTheSame =
                matchesField("role", expectedUser.role(), actualRoleOf(accountDetailsResponse), mismatch);
        boolean emailIsTheSame =
                matchesField("email", expectedUser.email(), accountDetailsResponse.getEmail(), mismatch);

        return nameIsTheSame && roleIsTheSame && emailIsTheSame;
    }

    @Override
    public void describeTo(Description description) {
        description.appendText("account details of user with name ").appendValue(expectedUser.name())
                .appendText(", role ").appendValue(expectedUser.role())
                .appendText(", email ").appendValue(expectedUser.email());
    }

    public static AccountInfoMatcher matchesUser(User expectedUser) {
        return new AccountInfoMatcher(expectedUser);
    }
}