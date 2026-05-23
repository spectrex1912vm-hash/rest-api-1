package tests;

import model.LoginBodyModel;
import model.LoginResponseModel;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExtendetTest {

    @Test
    void loginTest() {

        LoginBodyModel loginBody = new LoginBodyModel();
        loginBody.setEmail("testqa1912@gmail.com");
        loginBody.setPassword("qatest");

        LoginResponseModel loginResponse = given()
                .log().uri()
                .contentType(JSON)
                .body(loginBody)
                .when()
                .get("https://petstore.swagger.io/v2/user/John1")
                .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .extract().as(LoginResponseModel.class);

//        assertEquals("John", loginResponse.getUsername());
        assertThat(loginResponse.getUsername()).isEqualTo("John1");

    }
}
