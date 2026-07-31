package api;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PatchTest extends BaseTest {

    @Test
    public void testPatchRequest() {
        Map<String, Object> requestBody = Map.of(
                "status", "partially_updated"
        );

        Response response = getRequestSpec()
                .body(requestBody)
                .when()
                .patch("/patch")
                .then()
                .extract()
                .response();

        validateStatusCode(response, 200);

        Map<String, Object> json = response.jsonPath().getMap("$");
        Map<String, Object> data = (Map<String, Object>) json.get("data");

        // Проверяем, что все переданные поля присутствуют в ответе
        assertTrue(data.entrySet().containsAll(requestBody.entrySet()));
    }
}
