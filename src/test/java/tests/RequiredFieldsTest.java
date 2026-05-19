package tests;

import base.BaseTest;
import io.qameta.allure.Allure;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class RequiredFieldsTest extends BaseTest {

    @DisplayName("Nao deve criar booking sem firstname")
    @Test
    public void shouldNotCreateBookingWithoutFirstname() {

        Allure.step("Criando payload sem firstname");

        String payloadWithoutFirstname = """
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

        Allure.step("Enviando requisicao POST sem firstname");

        given()
                .contentType(ContentType.JSON)
                .body(payloadWithoutFirstname)
        .when()
                .post("/booking")
        .then()
                .statusCode(anyOf(is(400), is(500)));

        Allure.step("Validando retorno esperado para campo obrigatorio ausente");
    }

    @DisplayName("Nao deve criar booking sem lastname")
    @Test
    public void shouldNotCreateBookingWithoutLastname() {

        Allure.step("Criando payload sem lastname");

        String payloadWithoutLastname = """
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

        Allure.step("Enviando requisicao POST sem lastname");

        given()
                .contentType(ContentType.JSON)
                .body(payloadWithoutLastname)
        .when()
                .post("/booking")
        .then()
                .statusCode(anyOf(is(400), is(500)));

        Allure.step("Validando retorno esperado para campo obrigatorio ausente");
    }

    @DisplayName("Nao deve criar booking sem totalprice")
    @Test
    public void shouldNotCreateBookingWithoutTotalPrice() {

        Allure.step("Criando payload sem totalprice");

        String payloadWithoutTotalPrice = """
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
                .body(payloadWithoutTotalPrice)
        .when()
                .post("/booking")
        .then()
                .statusCode(anyOf(is(400), is(500)));

        Allure.step("Validando retorno esperado para campo obrigatorio ausente");
    }

    @DisplayName("Nao deve criar booking sem bookingdates")
    @Test
    public void shouldNotCreateBookingWithoutBookingDates() {

        Allure.step("Criando payload sem bookingdates");

        String payloadWithoutBookingDates = """
                {
                    "firstname": "Bruna",
                    "lastname": "Valnei",
                    "totalprice": 1500,
                    "depositpaid": true,
                    "additionalneeds": "Breakfast"
                }
                """;

        Allure.step("Enviando requisicao POST sem bookingdates");

        given()
                .contentType(ContentType.JSON)
                .body(payloadWithoutBookingDates)
        .when()
                .post("/booking")
        .then()
                .statusCode(anyOf(is(400), is(500)));

        Allure.step("Validando retorno esperado para campo obrigatorio ausente");
    }
}