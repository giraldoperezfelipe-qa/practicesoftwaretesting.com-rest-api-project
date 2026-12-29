package specs;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static helpers.GetConfigProperties.getApiUrl;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public final class Specs {
    //Every request must have this: base URI, accept header, Allure reporting
    public static RequestSpecification base() {
        return new RequestSpecBuilder()
                .setBaseUri(getApiUrl())
                .setContentType(ContentType.JSON)
                .addFilter(new AllureRestAssured())
                .build();
    }

    //Requests without a body and with authentication bearer (GET, DELETE)
    public static RequestSpecification authenticated(String token) {
        return new RequestSpecBuilder()
                .addRequestSpecification(base())
                .addHeader("Authorization", "Bearer " + token)
                .build();
    }

    public static ResponseSpecification expectedStatusCode(int expectedStatusCode) {
        return new ResponseSpecBuilder()
                .expectStatusCode(expectedStatusCode)
                .build();
    }

    public static ResponseSpecification matchesSchema(String schemaPath) {
        return new ResponseSpecBuilder()
                .expectBody(matchesJsonSchemaInClasspath(schemaPath))
                .build();
    }
}