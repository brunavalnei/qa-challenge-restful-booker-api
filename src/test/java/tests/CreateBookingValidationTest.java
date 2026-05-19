package tests;

import base.BaseTest;
import io.qameta.allure.Allure;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class CreateBookingValidationTest extends BaseTest {

    @DisplayName("Nao deve criar booking sem depositpaid")
    @Test
    public void naoDeveCriarBookingSemDepositPaid() {

        Allure.step("Criando payload sem campo depositpaid");

        String payloadInvalido = """
                {
                    "firstname": "Bruna",
                    "lastname": "Valnei",
                    "totalprice": 1500,
                    "bookingdates": {
                        "checkin": "2026-05-12",
                        "checkout": "2026-05-20"
                    },
                    "additionalneeds": "Breakfast"
                }
                """;

        Allure.step("Enviando requisicao POST sem depositpaid");

        given()
                .contentType(ContentType.JSON)
                .body(payloadInvalido)
        .when()
                .post("/booking")
        .then()
                .statusCode(500);

        Allure.step("Validando retorno HTTP 500");
    }

    @DisplayName("Nao deve criar booking sem totalprice")
    @Test
    public void naoDeveCriarBookingSemTotalPrice() {

        Allure.step("Criando payload sem campo totalprice");

        String payloadInvalido = """
                {
                    "firstname": "Bruna",
                    "lastname": "Valnei",
                    "depositpaid": true,
                    "bookingdates": {
                        "checkin": "2026-05-12",
                        "checkout": "2026-05-20"
                    },
                    "additionalneeds": "Breakfast"
                }
                """;

        Allure.step("Enviando requisicao POST sem totalprice");

        given()
                .contentType(ContentType.JSON)
                .body(payloadInvalido)
        .when()
                .post("/booking")
        .then()
                .statusCode(500);

        Allure.step("Validando retorno HTTP 500");
    }

    @DisplayName("Nao deve criar booking sem body")
    @Test
    public void naoDeveCriarBookingSemBody() {

        Allure.step("Enviando requisicao POST sem body");

        given()
                .contentType(ContentType.JSON)
                .body("")
        .when()
                .post("/booking")
        .then()
                .statusCode(500);

        Allure.step("Validando retorno HTTP 500");
    }

    @DisplayName("Nao deve criar booking com depositpaid vazio")
    @Test
    public void naoDeveCriarBookingComDepositPaidVazio() {

        Allure.step("Criando payload com depositpaid vazio");

        String payloadInvalido = """
                {
                    "firstname": "Bruna",
                    "lastname": "Valnei",
                    "totalprice": 1500,
                    "depositpaid": ,
                    "bookingdates": {
                        "checkin": "2026-05-12",
                        "checkout": "2026-05-20"
                    },
                    "additionalneeds": "Breakfast"
                }
                """;

        Allure.step("Enviando requisicao POST com depositpaid vazio");

        given()
                .contentType(ContentType.JSON)
                .body(payloadInvalido)
        .when()
                .post("/booking")
        .then()
                .statusCode(400);

        Allure.step("Validando retorno HTTP 400");
    }

    @DisplayName("Nao deve criar booking com totalprice vazio")
    @Test
    public void naoDeveCriarBookingComTotalPriceVazio() {

        Allure.step("Criando payload com totalprice vazio");

        String payloadInvalido = """
                {
                    "firstname": "Bruna",
                    "lastname": "Valnei",
                    "totalprice": ,
                    "depositpaid": true,
                    "bookingdates": {
                        "checkin": "2026-05-12",
                        "checkout": "2026-05-20"
                    },
                    "additionalneeds": "Breakfast"
                }
                """;

        Allure.step("Enviando requisicao POST com totalprice vazio");

        given()
                .contentType(ContentType.JSON)
                .body(payloadInvalido)
        .when()
                .post("/booking")
        .then()
                .statusCode(400);

        Allure.step("Validando retorno HTTP 400");
    }

    @Disabled("Bug conhecido: API aceita depositpaid com valor textual e retorna 200.")
    @DisplayName("Nao deve criar booking com depositpaid invalido")
    @Test
    public void naoDeveCriarBookingComDepositPaidInvalido() {

        Allure.step("Criando payload com depositpaid invalido");

        String payloadInvalido = """
                {
                    "firstname": "Bruna",
                    "lastname": "Valnei",
                    "totalprice": 1500,
                    "depositpaid": "sim",
                    "bookingdates": {
                        "checkin": "2026-05-12",
                        "checkout": "2026-05-20"
                    },
                    "additionalneeds": "Breakfast"
                }
                """;

        Allure.step("Executando teste de bug conhecido");

        given()
                .contentType(ContentType.JSON)
                .body(payloadInvalido)
        .when()
                .post("/booking")
        .then()
                .statusCode(400);

        Allure.step("API atualmente retorna HTTP 200 incorretamente");
    }

    @Disabled("Bug conhecido: API aceita totalprice textual e retorna 200.")
    @DisplayName("Nao deve criar booking com totalprice invalido")
    @Test
    public void naoDeveCriarBookingComTotalPriceInvalido() {

        Allure.step("Criando payload com totalprice invalido");

        String payloadInvalido = """
                {
                    "firstname": "Bruna",
                    "lastname": "Valnei",
                    "totalprice": "teste",
                    "depositpaid": true,
                    "bookingdates": {
                        "checkin": "2026-05-12",
                        "checkout": "2026-05-20"
                    },
                    "additionalneeds": "Breakfast"
                }
                """;

        Allure.step("Executando teste de bug conhecido");

        given()
                .contentType(ContentType.JSON)
                .body(payloadInvalido)
        .when()
                .post("/booking")
        .then()
                .statusCode(400);

        Allure.step("API atualmente retorna HTTP 200 incorretamente");
    }

    @Disabled("Bug conhecido: API permite criação sem firstname.")
    @DisplayName("Nao deve criar booking sem firstname")
    @Test
    public void naoDeveCriarBookingSemFirstname() {

        Allure.step("Criando payload sem firstname");

        String payloadInvalido = """
                {
                    "lastname": "Valnei",
                    "totalprice": 1500,
                    "depositpaid": true,
                    "bookingdates": {
                        "checkin": "2026-05-12",
                        "checkout": "2026-05-20"
                    },
                    "additionalneeds": "Breakfast"
                }
                """;

        Allure.step("Executando teste de bug conhecido");

        given()
                .contentType(ContentType.JSON)
                .body(payloadInvalido)
        .when()
                .post("/booking")
        .then()
                .statusCode(400);

        Allure.step("API atualmente retorna HTTP 200 incorretamente");
    }

    @Disabled("Bug conhecido: API permite criação sem lastname.")
    @DisplayName("Nao deve criar booking sem lastname")
    @Test
    public void naoDeveCriarBookingSemLastname() {

        Allure.step("Criando payload sem lastname");

        String payloadInvalido = """
                {
                    "firstname": "Bruna",
                    "totalprice": 1500,
                    "depositpaid": true,
                    "bookingdates": {
                        "checkin": "2026-05-12",
                        "checkout": "2026-05-20"
                    },
                    "additionalneeds": "Breakfast"
                }
                """;

        Allure.step("Executando teste de bug conhecido");

        given()
                .contentType(ContentType.JSON)
                .body(payloadInvalido)
        .when()
                .post("/booking")
        .then()
                .statusCode(400);

        Allure.step("API atualmente retorna HTTP 200 incorretamente");
    }

    @Disabled("Bug conhecido: API permite criação sem bookingdates.")
    @DisplayName("Nao deve criar booking sem bookingdates")
    @Test
    public void naoDeveCriarBookingSemBookingDates() {

        Allure.step("Criando payload sem bookingdates");

        String payloadInvalido = """
                {
                    "firstname": "Bruna",
                    "lastname": "Valnei",
                    "totalprice": 1500,
                    "depositpaid": true,
                    "additionalneeds": "Breakfast"
                }
                """;

        Allure.step("Executando teste de bug conhecido");

        given()
                .contentType(ContentType.JSON)
                .body(payloadInvalido)
        .when()
                .post("/booking")
        .then()
                .statusCode(400);

        Allure.step("API atualmente retorna HTTP 200 incorretamente");
    }
}