package api;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PutTest extends BaseTest {

    @Test
    public void testPutRequest() {
        Map<String, Object> requestBody = Map.of(
                "id", 123,
                "status", "updated"
        );

        Response response = getRequestSpec()
                .body(requestBody)
                .when()
                .put("/put")
                .then()
                .extract()
                .response();

        validateStatusCode(response, 200);

        Map<String, Object> json = response.jsonPath().getMap("$");
        Map<String, Object> data = (Map<String, Object>) json.get("data");

        assertEquals(requestBody, data);
    }
}
