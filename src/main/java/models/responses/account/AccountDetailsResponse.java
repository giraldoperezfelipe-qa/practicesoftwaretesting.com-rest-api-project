package models.responses.account;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
public class AccountDetailsResponse {
    @JsonProperty("address")
    private AddressDetails addressDetails;

    @JsonProperty("role")
    private String role;

    @JsonProperty("totp_enabled")
    private boolean totpEnabled;

    @JsonProperty("last_name")
    private String lastName;

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("failed_login_attempts")
    private int failedLoginAttempts;

    @JsonProperty("enabled")
    private boolean enabled;

    @JsonProperty("provider")
    private String provider;

    @JsonProperty("phone")
    private String phone;

    @JsonProperty("dob")
    private String dob;

    @JsonProperty("id")
    private String id;

    @JsonProperty("first_name")
    private String firstName;

    @JsonProperty("email")
    private String email;
}