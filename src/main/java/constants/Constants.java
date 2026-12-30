package constants;

public final class Constants {
    //Words
    public static final String UNAUTHORIZED = "Unauthorized";

    //API paths
    public static final String USER_PATH = "/users";
    public static final String LOGIN_PATH = "/login";
    public static final String ME_PATH = "/me";

    //Data providers paths
    public static final String INVALID_FORM_LOGIN_DATA_PROVIDERS_PATH =
            "dataproviders.InvalidLoginData#";
    public static final String USERS_TO_LOGIN_DATA_PROVIDERS_PATH =
            "dataproviders.UsersToLogin#";

    //Schemas paths
    public static final String ACCOUNT_SCHEMA_PATH = "schemas/account-response-schema.json";
    public static final String LOGIN_RESPONSE_SCHEMA_PATH = "schemas/login-response-schema.json";

    //Errors
    public static final String LOGIN_ERROR_IS_NOT_MATCHING_ERROR =
            "Login error in response doesn't match, please check. Current one is: ";
    public static final String ACCOUNT_INFO_ERROR_DOES_NOT_MATCH =
            "Account info error doesn't match, please check. Current one is: ";

    //Other constants
    public static final String JWT_REGEX =
            "^[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+$";
}