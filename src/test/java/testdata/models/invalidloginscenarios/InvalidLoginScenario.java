package testdata.models.invalidloginscenarios;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InvalidLoginScenario {
    public String title;

    public Object email;

    public String password;

    public String error;

    @JsonProperty("response_code")
    public Integer responseCode;

    @Override
    public String toString() {
        return title != null ? title : "Unnamed Scenario";
    }
}
