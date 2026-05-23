package tests;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;

public class PetStoreTest {

    @Test
    void findUser() {
        given()
                .when()
                .get("https://petstore.swagger.io/v2/user/John")
                .then()
                .log().all()
                .statusCode(200)
                .body("id", is(99123));
    }
}
