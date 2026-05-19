package tests;

import base.BaseTest;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PingTest extends BaseTest {

    @DisplayName("Deve validar health check da API")
    @Test
    public void shouldReturnHealthCheck() {

        Allure.step("Executando requisicao GET no endpoint /ping");

        given()
        .when()
                .get("/ping")
        .then()
                .statusCode(201)
                .body(equalTo("Created"));

        Allure.step("Validando retorno HTTP 201 e mensagem Created");
    }
}