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

public class PutBookingValidationTest extends BaseTest {

    @DisplayName("Deve atualizar booking com sucesso")
    @Test
    public void deveAtualizarBookingComSucesso() {

        Allure.step("Gerando token de autenticacao");
        String token = AuthService.getToken();

        Allure.step("Criando booking para atualizacao");
        Integer bookingId = criarBooking();

        String payloadAtualizado = """
                {
                    "firstname": "Bruna",
                    "lastname": "Valnei",
                    "totalprice": 2000,
                    "depositpaid": false,
                    "bookingdates": {
                        "checkin": "2026-06-01",
                        "checkout": "2026-06-10"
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
                .body("depositpaid", equalTo(false))
                .body("bookingdates.checkin", equalTo("2026-06-01"))
                .body("bookingdates.checkout", equalTo("2026-06-10"))
                .body("additionalneeds", equalTo("Dinner"));

        Allure.step("Excluindo booking atualizado");
        deletarBooking(bookingId, token);

        Allure.step("Validando que booking excluido retorna 404");
        given()
        .when()
                .get("/booking/" + bookingId)
        .then()
                .statusCode(404);
    }

    @DisplayName("Nao deve atualizar booking sem depositpaid")
    @Test
    public void naoDeveAtualizarBookingSemDepositPaid() {

        Allure.step("Gerando token de autenticacao");
        String token = AuthService.getToken();

        Allure.step("Criando booking para validacao negativa");
        Integer bookingId = criarBooking();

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

        Allure.step("Executando PUT sem depositpaid");
        given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("Cookie", "token=" + token)
                .body(payloadInvalido)
        .when()
                .put("/booking/" + bookingId)
        .then()
                .statusCode(400);

        Allure.step("Excluindo booking criado");
        deletarBooking(bookingId, token);
    }

    @DisplayName("Nao deve atualizar booking sem totalprice")
    @Test
    public void naoDeveAtualizarBookingSemTotalPrice() {

        Allure.step("Gerando token de autenticacao");
        String token = AuthService.getToken();

        Allure.step("Criando booking para validacao negativa");
        Integer bookingId = criarBooking();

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

        Allure.step("Executando PUT sem totalprice");
        given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("Cookie", "token=" + token)
                .body(payloadInvalido)
        .when()
                .put("/booking/" + bookingId)
        .then()
                .statusCode(400);

        Allure.step("Excluindo booking criado");
        deletarBooking(bookingId, token);
    }

    @DisplayName("Nao deve atualizar booking sem body")
    @Test
    public void naoDeveAtualizarBookingSemBody() {

        Allure.step("Gerando token de autenticacao");
        String token = AuthService.getToken();

        Allure.step("Criando booking para validacao negativa");
        Integer bookingId = criarBooking();

        Allure.step("Executando PUT sem body");
        given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("Cookie", "token=" + token)
                .body("")
        .when()
                .put("/booking/" + bookingId)
        .then()
                .statusCode(400);

        Allure.step("Excluindo booking criado");
        deletarBooking(bookingId, token);
    }

    @DisplayName("Nao deve atualizar booking com depositpaid vazio")
    @Test
    public void naoDeveAtualizarBookingComDepositPaidVazio() {

        Allure.step("Gerando token de autenticacao");
        String token = AuthService.getToken();

        Allure.step("Criando booking para validacao negativa");
        Integer bookingId = criarBooking();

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

        Allure.step("Executando PUT com depositpaid vazio");
        given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("Cookie", "token=" + token)
                .body(payloadInvalido)
        .when()
                .put("/booking/" + bookingId)
        .then()
                .statusCode(400);

        Allure.step("Excluindo booking criado");
        deletarBooking(bookingId, token);
    }

    @DisplayName("Nao deve atualizar booking com totalprice vazio")
    @Test
    public void naoDeveAtualizarBookingComTotalPriceVazio() {

        Allure.step("Gerando token de autenticacao");
        String token = AuthService.getToken();

        Allure.step("Criando booking para validacao negativa");
        Integer bookingId = criarBooking();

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

        Allure.step("Executando PUT com totalprice vazio");
        given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("Cookie", "token=" + token)
                .body(payloadInvalido)
        .when()
                .put("/booking/" + bookingId)
        .then()
                .statusCode(400);

        Allure.step("Excluindo booking criado");
        deletarBooking(bookingId, token);
    }

    private Integer criarBooking() {

        Allure.step("Criando massa de booking");

        return given()
                .contentType(ContentType.JSON)
                .body(BookingPayload.createBookingPayload())
        .when()
                .post("/booking")
        .then()
                .statusCode(200)
                .body("bookingid", notNullValue())
                .extract()
                .path("bookingid");
    }

    private void deletarBooking(Integer bookingId, String token) {

        Allure.step("Deletando massa criada");

        given()
                .header("Cookie", "token=" + token)
        .when()
                .delete("/booking/" + bookingId)
        .then()
                .statusCode(201);
    }
}