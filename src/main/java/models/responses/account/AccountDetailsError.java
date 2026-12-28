package models.responses.account;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
public class AccountDetailsError {
    @JsonProperty("message")
    private String message;
}
