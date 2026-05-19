package tests;

import base.BaseTest;
import io.qameta.allure.Allure;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import payloads.BookingPayload;
import utils.AuthService;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class BookingCrudTest extends BaseTest {

    @DisplayName("Deve criar consultar atualizar e excluir booking com sucesso")
    @Test
    public void deveCriarConsultarAtualizarEExcluirBookingComSucesso() {

        Allure.step("Gerando token de autenticacao");

        String token = AuthService.getToken();

        Allure.step("Criando booking");

        Integer bookingId =
                given()
                        .contentType(ContentType.JSON)
                        .body(BookingPayload.createBookingPayload())
                .when()
                        .post("/booking")
                .then()
                        .statusCode(200)
                        .body("bookingid", notNullValue())
                        .body("booking.firstname", equalTo("Bruna"))
                        .body("booking.lastname", equalTo("Valnei"))
                        .body("booking.totalprice", equalTo(1500))
                        .body("booking.depositpaid", equalTo(true))
                        .extract()
                        .path("bookingid");

        Allure.step("Consultando booking criado");

        given()
        .when()
                .get("/booking/" + bookingId)
        .then()
                .statusCode(200)
                .body("firstname", equalTo("Bruna"))
                .body("lastname", equalTo("Valnei"))
                .body("totalprice", equalTo(1500))
                .body("depositpaid", equalTo(true))
                .body("bookingdates.checkin", equalTo("2026-05-12"))
                .body("bookingdates.checkout", equalTo("2026-05-20"))
                .body("additionalneeds", equalTo("Breakfast"));

        String payloadAtualizado = """
                {
                    "firstname": "Bruna",
                    "lastname": "Valnei",
                    "totalprice": 2000,
                    "depositpaid": true,
                    "bookingdates": {
                        "checkin": "2026-05-12",
                        "checkout": "2026-05-20"
                    },
                    "additionalneeds": "Dinner"
                }
                """;

        Allure.step("Atualizando booking");

        given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("Cookie", "token=" + token)
                .body(payloadAtualizado)
        .when()
                .put("/booking/" + bookingId)
        .then()
                .statusCode(200)
                .body("firstname", equalTo("Bruna"))
                .body("lastname", equalTo("Valnei"))
                .body("totalprice", equalTo(2000))
                .body("additionalneeds", equalTo("Dinner"));

        Allure.step("Consultando booking atualizado");

        given()
        .when()
                .get("/booking/" + bookingId)
        .then()
                .statusCode(200)
                .body("firstname", equalTo("Bruna"))
                .body("lastname", equalTo("Valnei"))
                .body("totalprice", equalTo(2000))
                .body("depositpaid", equalTo(true))
                .body("bookingdates.checkin", equalTo("2026-05-12"))
                .body("bookingdates.checkout", equalTo("2026-05-20"))
                .body("additionalneeds", equalTo("Dinner"));

        Allure.step("Excluindo booking");

        given()
                .header("Cookie", "token=" + token)
        .when()
                .delete("/booking/" + bookingId)
        .then()
                .statusCode(201);

        Allure.step("Validando que booking excluido nao pode mais ser consultado");

        given()
        .when()
                .get("/booking/" + bookingId)
        .then()
                .statusCode(404);
    }
}