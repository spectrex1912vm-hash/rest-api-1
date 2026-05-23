package tests;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class GoRestTest {

    @Test
    void autTest() {
        String email = "test" + System.currentTimeMillis() + "@mail.com";


        given()
                .log().uri()
                .baseUri("https://gorest.co.in")
                .header("Authorization", "Bearer af467e2facc7e39464f71f26017d8cb94ec0e75bf67e556627be6ff43d6af298")
                .contentType(ContentType.JSON)
                .body("{ \"name\": \"John\", \"gender\": \"male\", \"email\": \"" + email + "\", \"status\": \"active\" }")
                .when()
                .post("/public/v2/users")
                .then()
                .log().status()
                .statusCode(201)
                .log().body()
                .body("name", equalTo("John"))
                .body("email", equalTo(email))
                .body("status", equalTo("active"));

    }

}
