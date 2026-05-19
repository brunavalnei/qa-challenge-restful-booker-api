package tests;

import base.BaseTest;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.AuthService;

import static org.assertj.core.api.Assertions.assertThat;

public class AuthTest extends BaseTest {

    @DisplayName("Deve gerar token de autenticacao com sucesso")
    @Test
    public void shouldGenerateTokenSuccessfully() {

        Allure.step("Gerando token de autenticacao");

        String token = AuthService.getToken();

        Allure.step("Validando token retornado");

        assertThat(token)
                .isNotNull()
                .isNotBlank();

        Allure.step("Token gerado com sucesso");
    }
}