package testdata.models.invalidloginscenarios;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InvalidLoginScenario {
    @JsonProperty("title")
    public String title;

    @JsonProperty("email")
    public Object email;

    @JsonProperty("password")
    public String password;

    @JsonProperty("error")
    public String error;

    @JsonProperty("response_code")
    public Integer responseCode;

    @Override
    public String toString() {
        return title != null ? title : "Unnamed Scenario";
    }
}
