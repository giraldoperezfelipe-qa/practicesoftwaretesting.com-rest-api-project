package models.responses.login;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

import static constants.LoginFieldsResponse.*;

@Getter
public class LoginResponse {
    @JsonProperty(ACCESS_TOKEN)
    private String accessToken;

    @JsonProperty(TOKEN_TYPE)
    private String tokenType;

    @JsonProperty(EXPIRES_IN)
    private int expiresIn;
}