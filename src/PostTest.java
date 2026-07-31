package api;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PostTest extends BaseTest {

    @Test
    public void testPostRequest() {
        Map<String, Object> requestBody = Map.of(
                "name", "Alice",
                "age", 25,
                "city", "Moscow"
        );

        Response response = getRequestSpec()
                .body(requestBody)
                .when()
                .post("/post")
                .then()
                .extract()
                .response();

        validateStatusCode(response, 200);

        Map<String, Object> json = response.jsonPath().getMap("$");

        // Проверяем, что отправленные данные совпадают с полученными
        Map<String, Object> data = (Map<String, Object>) json.get("data");
        assertEquals(requestBody, data);
    }
}
