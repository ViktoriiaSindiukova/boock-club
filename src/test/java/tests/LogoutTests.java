package tests;

import models.login.BadRequestResponseModel;
import models.logout.LogoutRequestModel;
import models.user.TestUser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static data.TestData.*;
import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.Assertions.assertThat;
import static specs.AuthSpec.*;

@DisplayName("Разлогиневание пользователя")
public class LogoutTests extends BaseTest {

    TestUser user;

    @BeforeEach
    void createTestUser() {
        user = helper.createAuthorizedUser();
    }

    @Test
    @DisplayName("Успешное разлогиневание пользователя")
    void shouldSuccessfullyLogout() {
        String refresh = user.tokens().refresh();

        step("Отправление запроса на logout и проверка результата", () ->
                api.authApiClient
                        .logout(new LogoutRequestModel(refresh))
                        .then()
                        .spec(successLogoutResponseSpec)
        );
    }

    @Test
    @DisplayName("Ошибка при неправильном теле запроса")
    void shouldReturnExceptionWithInvalidContentType() {
        String refresh = user.tokens().refresh();

        BadRequestResponseModel errorLoginModel = step("Отправление запроса на logout с неправильным телом запроса", () ->
                api.authApiClient
                        .logout(refresh)
                        .then()
                        .spec(invalidContentTypeLogoutResponseSpec)
                        .extract()
                        .as(BadRequestResponseModel.class)
        );

        step("Проверка результата", () ->
                assertThat(errorLoginModel.detail()).isEqualTo(invalidContentTypeErrorText)
        );
    }

    @Test
    @DisplayName("Ошибка при невалидном токене")
    void shouldReturnExceptionWithInvalidToken() {
        BadRequestResponseModel errorLoginModel = step("Отправление запроса на logout c невалидным токеном", () ->
                api.authApiClient
                        .logout(new LogoutRequestModel("token"))
                        .then()
                        .spec(badRequestResponseSpec)
                        .extract()
                        .as(BadRequestResponseModel.class)
        );

        step("Проверка результата", () -> {
            assertThat(errorLoginModel.detail()).isEqualTo(invalidTokenText);
            assertThat(errorLoginModel.code()).isEqualTo(invalidTokenCode);
        });
    }
}
