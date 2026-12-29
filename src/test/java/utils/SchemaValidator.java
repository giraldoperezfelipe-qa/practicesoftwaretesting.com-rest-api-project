package utils;

import io.qameta.allure.Allure;
import io.restassured.response.Response;
import specs.Specs;

public final class SchemaValidator {
    public static void validate(Response response, String schemaPath) {
        String schemaAsString = JsonDataReader.readAsString(schemaPath);

        Allure.step("JSON schema validation: " + schemaPath, () -> {
            Allure.attachment("Schema", "application/json", schemaAsString);
            response.then().spec(Specs.matchesSchema(schemaPath));
        });
    }
}