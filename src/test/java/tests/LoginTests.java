package tests;

import models.login.BadRequestResponseModel;
import models.login.UserAccessDataResponseModel;
import models.registration.request.UserCredentialsModel;
import models.registration.response.UserValidationErrorResponseModel;
import models.user.RegisteredUser;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import static data.TestData.*;
import static io.qameta.allure.Allure.step;
import static io.restassured.path.json.JsonPath.from;
import static org.assertj.core.api.Assertions.assertThat;
import static specs.AuthSpec.badRequestResponseSpec;
import static specs.AuthSpec.successLoginResponseSpec;
import static specs.RegistrationSpec.*;

@DisplayName("Авторизация пользователя")
public class LoginTests extends BaseTest {

    static RegisteredUser registeredUser;

    @BeforeAll
    static void createTestUser() {
        registeredUser = helper.registerUser();
    }

    @Test
    @DisplayName("Успешная авторизация")
    void shouldSuccessfullyAuthorize() {
        UserAccessDataResponseModel response = step("Отправление запроса на авторизацию и получение ответа", () ->
                api.authApiClient
                        .login(registeredUser.credentials())
                        .then()
                        .spec(successLoginResponseSpec)
                        .extract()
                        .as(UserAccessDataResponseModel.class)
        );

        String accessPayload = decodePayload(response.access());
        String refreshPayload = decodePayload(response.refresh());

        step("Проверка результата", () -> {
            assertThat(from(accessPayload).getString("token_type"))
                    .isEqualTo("access");

            assertThat(from(refreshPayload).getString("token_type"))
                    .isEqualTo("refresh");

            assertThat(from(accessPayload).getInt("user_id"))
                    .isEqualTo(registeredUser.user().id());

            assertThat(from(refreshPayload).getInt("user_id"))
                    .isEqualTo(registeredUser.user().id());
        });
    }

    @Test
    @DisplayName("Ошибка авторизации при неверном пароле")
    void shouldHaveExceptionWhitWrongPassword() {
        BadRequestResponseModel errorLoginModel = step("Отправление запроса на авторизацию с неверным паролем", () ->
                api.authApiClient
                        .login(new UserCredentialsModel(registeredUser.credentials().username(), "password"))
                        .then()
                        .spec(badRequestResponseSpec)
                        .extract()
                        .as(BadRequestResponseModel.class)
        );

        step("Проверка результата", () ->
                assertThat(errorLoginModel.detail()).isEqualTo(wrongUsernameOrPasswordText)
        );
    }

    @Test
    @DisplayName("Ошибка авторизации при отсутствии логина и пароля")
    void shouldHaveExceptionWithoutCredentials() {
        UserValidationErrorResponseModel response = step("Отправление запроса на авторизацию без логна и пароля", () ->
                api.authApiClient
                        .login(new UserCredentialsModel(null, null))
                        .then()
                        .spec(validationErrorResponseSpec)
                        .extract()
                        .as(UserValidationErrorResponseModel.class)
        );

        step("Проверка результата", () -> {
            assertThat(response.username().getFirst()).isEqualTo(requiredFieldNorBeNullText);
            assertThat(response.password().getFirst()).isEqualTo(requiredFieldNorBeNullText);
        });
    }

    private String decodePayload(String token) {
        String[] parts = token.split("\\.");
        byte[] decodedBytes = Base64.getUrlDecoder().decode(parts[1]);

        return new String(decodedBytes, StandardCharsets.UTF_8);
    }
}
