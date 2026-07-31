package api;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GetTest extends BaseTest {

    @Test
    public void testGetRequest() {
        Map<String, String> queryParams = Map.of(
                "name", "John",
                "age", "30"
        );

        Response response = getRequestSpec()
                .queryParams(queryParams)
                .when()
                .get("/get")
                .then()
                .extract()
                .response();

        // Проверка статуса
        validateStatusCode(response, 200);

        // Проверка тела ответа
        Map<String, Object> json = response.jsonPath().getMap("$");

        assertEquals("https://postman-echo.com/get?name=John&age=30", json.get("url"));
        assertEquals(queryParams, json.get("args"));
        assertTrue(json.containsKey("headers"));
    }
}
