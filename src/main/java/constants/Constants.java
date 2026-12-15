package constants;

public final class Constants {
    //Paths
    public static final String USER_LOGIN_API_PATH = "/users/login";
    public static final String INVALID_FORM_LOGIN_DATA_PROVIDERS_PATH =
            "dataproviders.InvalidLoginData#";
    public static final String USERS_TO_LOGIN_DATA_PROVIDERS_PATH =
            "dataproviders.UsersToLogin#";

    //Errors
    public static final String TOKEN_TYPE_IS_NOT_MATCHING_ERROR =
            "Token type is not correct, please check. Current one is: ";
    public static final String EXPIRATION_TIME_CHANGED_ERROR =
            "Expiration time is not 300, please check. Current one is: ";
    public static final String ACCESS_TOKEN_IS_NOT_A_JWT_ERROR =
            "Access token is not a JWT, please check. Current one is: ";
    public static final String LOGIN_ERROR_IS_NOT_MATCHING =
            "Login error in response doesn't match, please check. Current one is: ";

    //Other constants
    public static final String JWT_REGEX =
            "^[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+$";
}