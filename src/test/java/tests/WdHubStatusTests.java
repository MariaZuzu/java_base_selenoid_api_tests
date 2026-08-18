package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

public class WdHubStatusTests extends TestBase {

    @DisplayName("Успешный статус код 200")
    @Test
    public void statusTest() {
        given()
                .log().all()
                .auth().basic("user1","1234")
                .when()
                .get("/wd/hub/status")
                .then()
                .log().all()
                .statusCode(200)
                .body("value.ready", is(true));
    }

    @DisplayName("Ошибка авторизации 401")
    @Test
    public void unauthorizedStatusTest() {
        given()
                .log().all()
                .when()
                .get("/wd/hub/status")
                .then()
                .log().all()
                .statusCode(401)
                .body(containsString("Authorization Required"));
    }

    @DisplayName("Ошибка 404")
    @Test
    public void badRequestStatusTest() {
        given()
                .log().uri()
                .log().method()
                .log().headers()
                .auth().basic("user1", "1234")
                .when()
                .get("/wd/hubs")
                .then()
                .log().all()
                .statusCode(404)
                .body(containsString("page not found"));
    }

    @DisplayName("Проверка соответствия ответа Json-схеме")
    @Test
    public void checkJsonSchemaTest() {
        given()
                .log().all()
                .auth().basic("user1","1234")
                .when()
                .get("/wd/hub/status")
                .then()
                .log().all()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("status_response_schema_wdhub.json"));
    }

    @DisplayName("Проверка содержимого в message")
    @Test
    public void checkMessageContent() {
        given()
                .log().all()
                .auth().basic("user1", "1234")
                .when()
                .get("/wd/hub/status")
                .then()
                .log().all()
                .statusCode(200)
                .body("value.message", equalTo("Selenoid v3.0.13 built at 2026-08-17_02:27:57AM"));
    }

    @DisplayName("Проверка содержимого в ready")
    @Test
    public void checkReadyValue() {
        given()
                .log().all()
                .auth().basic("user1", "1234")
                .when()
                .get("/wd/hub/status")
                .then()
                .log().all()
                .statusCode(200)
                .body("value.ready", is(true));
    }
}
