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

public class GetBookingValidationTest extends BaseTest {

    @DisplayName("Deve consultar booking com sucesso e excluir massa criada")
    @Test
    public void deveConsultarBookingComSucessoEExcluirMassaCriada() {

        Allure.step("Gerando token de autenticacao");

        String token = AuthService.getToken();

        Allure.step("Criando booking para consulta");

        Integer bookingId = given()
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
                .body("booking.bookingdates.checkin", equalTo("2026-05-12"))
                .body("booking.bookingdates.checkout", equalTo("2026-05-20"))
                .body("booking.additionalneeds", equalTo("Breakfast"))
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

        Allure.step("Excluindo booking criado");

        given()
                .header("Cookie", "token=" + token)
        .when()
                .delete("/booking/" + bookingId)
        .then()
                .statusCode(201);

        Allure.step("Validando retorno 404 apos exclusao");

        given()
        .when()
                .get("/booking/" + bookingId)
        .then()
                .statusCode(404);
    }

    @DisplayName("Nao deve consultar booking inexistente")
    @Test
    public void naoDeveConsultarBookingInexistente() {

        Allure.step("Consultando booking inexistente");

        given()
        .when()
                .get("/booking/999999999")
        .then()
                .statusCode(404);

        Allure.step("Validando retorno HTTP 404");
    }

    @DisplayName("Deve buscar booking por firstname")
    @Test
    public void deveBuscarBookingPorFirstname() {

        Allure.step("Criando booking para busca por firstname");

        Integer bookingId = given()
                .contentType(ContentType.JSON)
                .body(BookingPayload.createBookingPayload())
        .when()
                .post("/booking")
        .then()
                .statusCode(200)
                .body("bookingid", notNullValue())
                .extract()
                .path("bookingid");

        Allure.step("Executando busca por firstname");

        given()
        .when()
                .get("/booking?firstname=Bruna")
        .then()
                .statusCode(200)
                .body("bookingid", hasItem(bookingId));

        Allure.step("Validando booking retornado na busca");
    }

    @DisplayName("Deve buscar booking por lastname")
    @Test
    public void deveBuscarBookingPorLastname() {

        Allure.step("Criando booking para busca por lastname");

        Integer bookingId = given()
                .contentType(ContentType.JSON)
                .body(BookingPayload.createBookingPayload())
        .when()
                .post("/booking")
        .then()
                .statusCode(200)
                .body("bookingid", notNullValue())
                .extract()
                .path("bookingid");

        Allure.step("Executando busca por lastname");

        given()
        .when()
                .get("/booking?lastname=Valnei")
        .then()
                .statusCode(200)
                .body("bookingid", hasItem(bookingId));

        Allure.step("Validando booking retornado na busca");
    }

    @DisplayName("Deve buscar booking por checkin e checkout")
    @Test
    public void deveBuscarBookingPorCheckinECheckout() {

        Allure.step("Executando busca por checkin e checkout");

        given()
        .when()
                .get("/booking?checkin=2026-05-12&checkout=2026-05-20")
        .then()
                .statusCode(200);

        Allure.step("Validando retorno HTTP 200");
    }
}