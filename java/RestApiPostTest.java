import static io.restassured.RestAssured.given;

import org.json.JSONObject;
import org.junit.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class RestApiPostTest {

    @Test
    public void createObject() {

        RestAssured.baseURI = "https://api.restful-api.dev";

        // Creating JSON Body
        JSONObject body = new JSONObject();
        body.put("name", "Test Object");
        body.put("data", new JSONObject()
                .put("year", 2025)
                .put("price", 1999)
                .put("cpu", "Intel i7")
        );

        Response response =
                given()
                        .header("Content-Type", "application/json")
                        .body(body.toString())
                .when()
                        .post("/objects")
                .then()
                        .log().all()
                        .statusCode(200)
                        .extract().response();

        System.out.println("Response Body: " + response.asString());
    }
}
