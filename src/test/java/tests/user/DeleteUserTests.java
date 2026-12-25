package tests.user;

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
import static specs.UserSpec.*;

@DisplayName("Удаление пользователя")
public class DeleteUserTests extends BaseTest {

    @Test
    @DisplayName("Успешное удаление пользователя")
    void shouldSuccessfullyDeleteUser() {
        TestUser user = helper.createAuthorizedUser();

        step("Отправление запроса delete с токеном и проверка ответа", () -> api.userApiClient
                .deleteUser(user.tokens().access())
                .then()
                .spec(noContentResponseSpec)
        );
    }


    @Test
    @DisplayName("Ошибка удаленя при передаче невалидного токена")
    void shouldHaveErrorAuthorizationWithInvalidToken() {
        InvalidTokenResponseModel response = step("Отправление запроса delete с невалидным токеном", () ->
                api.userApiClient
                        .deleteUser(UUID.randomUUID().toString())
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
    @DisplayName("Ошибка удаления при передаче токена несуществующего пользователя")
    void shouldReturnNotFoundWhenUserDoesNotExist() {
        InvalidTokenResponseModel response = step("Отправление запроса delete с протухшим токеном", () ->
                api.userApiClient
                        .deleteUser("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9." +
                                "eyJ0b2tlbl90eXBlIjoiYWNjZXNzIiwiZXhwIjoxNzk4NDU0MTIzLCJpYXQ" +
                                "iOjE3OTc4NDkzMjMsImp0aSI6ImQwMjMwNjVmYTE3MzRmYWU4ZWFhZTQ5Ym" +
                                "M1MjY1NmRiIiwidXNlcl9pZCI6MTQ1NTZ9.HxWSOGoKogC8_nSkfKQ_EZOdd2uslgqYsxeAMPOvGYc")
                        .then()
                        .spec(badRequestResponseSpec)
                        .extract()
                        .as(InvalidTokenResponseModel.class)
        );

        step("Проверка ответа", () -> {
            assertThat(response.code()).isEqualTo(userNotFoundCode);
            assertThat(response.detail()).isEqualTo(userNotFoundText);
        });
    }

}
