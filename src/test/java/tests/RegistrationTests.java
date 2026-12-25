package tests;

import models.registration.response.UserValidationErrorResponseModel;
import models.registration.request.UserCredentialsModel;
import models.registration.response.UserInfoResponseModel;
import models.user.RegisteredUser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static data.TestData.*;
import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static specs.RegistrationSpec.*;

@DisplayName("Регистрация пользователя")
public class RegistrationTests extends BaseTest {

    @Test
    @DisplayName("Успешная регистрация пользователя")
    void shouldRegisterNewUserSuccessfully() {
        RegisteredUser user = helper.registerUser();
        UserInfoResponseModel response = user.user();

        step("Проверка полей на соотвествие", () -> {
            assertThat(response.id()).isGreaterThan(0);
            assertThat(user.credentials().username()).isEqualTo(response.username());
            assertThat(response.remoteAddr()).matches(registrationIPRegexp);
        });
    }

    @Test
    @DisplayName("Ошибка регистрации при неуникальном username")
    void shouldReturnErrorWhenRegisteringExistingUser() {
        UserCredentialsModel userCredentials = helper.registerUser().credentials();

        UserValidationErrorResponseModel secondRegistration = step("Повторная регистрация пользователя со старыми данными", () ->
                getValidationErrorResponse(userCredentials)
        );

        step("Проверка ошибки", () ->
                assertThat(secondRegistration.username().getFirst())
                        .isEqualTo(alreadyExistsUserText)
        );
    }

    @Test
    @DisplayName("Ошибка при отсутствии username и password")
    void shouldReturnErrorWithoutRequiredFields() {
        UserCredentialsModel data = new UserCredentialsModel(null, null);

        UserValidationErrorResponseModel response = step("Регистрация пользователя без password и username", () ->
                getValidationErrorResponse(data)
        );

        step("Проверка ошибки", () -> {
                    assertThat(response.username().getFirst())
                            .isEqualTo(requiredFieldNorBeNullText);
                    assertThat(response.password().getFirst())
                            .isEqualTo(requiredFieldNorBeNullText);
                }
        );
    }

    @Test
    @DisplayName("Ошибка при отсутствии password")
    void shouldReturnErrorWithoutPassword() {
        UserCredentialsModel data = new UserCredentialsModel(userName, null);

        UserValidationErrorResponseModel response = step("Регистрация пользователя без password", () ->
                getValidationErrorResponse(data)
        );

        step("Проверка ошибки", () ->
                assertThat(response.password().getFirst())
                        .isEqualTo(requiredFieldNorBeNullText)
        );

    }

    @Test
    @DisplayName("Ошибка при отсутствии username")
    void shouldReturnErrorWithoutUsername() {
        UserCredentialsModel data = new UserCredentialsModel(null, password);

        UserValidationErrorResponseModel response = step("Регистрация пользователя без username", () ->
                getValidationErrorResponse(data)
        );

        step("Проверка ошибки", () ->
                assertThat(response.username().getFirst())
                        .isEqualTo(requiredFieldNorBeNullText)
        );
    }

    private UserValidationErrorResponseModel getValidationErrorResponse(UserCredentialsModel data) {
        return api
                .userApiClient
                .sendRegistrationResponse(data)
                .then()
                .spec(validationErrorResponseSpec)
                .extract()
                .as(UserValidationErrorResponseModel.class);

    }
}
