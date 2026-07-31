package api;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DeleteTest extends BaseTest {

    @Test
    public void testDeleteRequest() {
        Response response = getRequestSpec()
                .when()
                .delete("/delete")
                .then()
                .extract()
                .response();

        validateStatusCode(response, 200);

        String message = response.jsonPath().getString("message");
        assertEquals("ok", message);
    }
}
