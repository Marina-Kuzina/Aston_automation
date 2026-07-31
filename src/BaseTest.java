package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

import static io.restassured.RestAssured.given;

public class BaseTest {

    protected static final String BASE_URL = "https://postman-echo.com";

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = BASE_URL;
    }

    protected RequestSpecification getRequestSpec() {
        return given()
                .header("Content-Type", "application/json")
                .log().all();
    }

    protected void validateStatusCode(Response response, int expectedStatus) {
        response.then().statusCode(expectedStatus);
    }
}
