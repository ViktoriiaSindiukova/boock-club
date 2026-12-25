package tests.user;

import models.login.BadRequestResponseModel;
import models.registration.response.UserInfoResponseModel;
import models.user.response.InvalidTokenResponseModel;
import models.user.TestUser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tests.BaseTest;

import java.util.UUID;

import static data.TestData.*;
import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static specs.AuthSpec.badRequestResponseSpec;
import static specs.UserSpec.validationTokenErrorResponseSpec;

@DisplayName("Получение информации о пользователе")
public class GetUserTests extends BaseTest {

    @Test
    @DisplayName("Успешное получение пользовательских данных")
    void shouldSuccessfullyGetUserInfo() {
        TestUser user = helper.createAuthorizedUser();

        UserInfoResponseModel response = helper.getUserInformation(user.tokens().access());

        step("Проверка ответа", () -> {
            assertThat(response.id()).isGreaterThan(0);
            assertThat(response.username()).isEqualTo(user.credentials().username());
            assertThat(response.remoteAddr()).matches(registrationIPRegexp);
        });
    }

    @Test
    @DisplayName("Ошибка получения при передаче невалидного токена")
    void shouldHaveErrorAuthorizationWithInvalidToken() {
        InvalidTokenResponseModel response = step("Выполнение get запроса с невалидным токеном", () ->
                api.userApiClient
                        .getUser(UUID.randomUUID().toString())
                        .then()
                        .spec(validationTokenErrorResponseSpec)
                        .extract()
                        .as(InvalidTokenResponseModel.class)
        );

        step("Проверка ответа", () -> {
            assertThat(response.code()).isEqualTo(invalidTokenCode);
            assertThat(response.messages().size()).isEqualTo(1);
            assertThat(response.messages().getFirst().message())
                    .isEqualTo(invalidTokenText);
        });
    }

    @Test
    @DisplayName("Ошибка получения при отсутвии токена")
    void shouldHaveErrorAuthorizationWithoutToken() {
        BadRequestResponseModel response = step("Выполнение get запроса без токена", () ->
                api.userApiClient
                        .getUser()
                        .then()
                        .spec(badRequestResponseSpec)
                        .extract()
                        .as(BadRequestResponseModel.class)
        );

        step("Проверка ответа", () ->
                assertThat(response.detail()).isEqualTo(authenticationErrorText)
        );
    }
}
