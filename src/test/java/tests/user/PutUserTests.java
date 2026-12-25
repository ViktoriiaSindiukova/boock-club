package tests.user;

import data.TestDataGenerator;
import models.registration.response.UserInfoResponseModel;
import models.user.request.UserUpdateRequestModel;
import models.user.response.UserUpdateValidationErrorResponseModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tests.BaseTest;

import static data.TestData.*;
import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static specs.UserSpec.successGetUserInfoResponseSpec;
import static specs.UserSpec.validationErrorUpdateUserResponseSpec;

@DisplayName("Изменение пользовательских данных")
public class PutUserTests extends BaseTest {

    String token;

    @BeforeEach
    void authorize() {
        token = helper.createAuthorizedUser().tokens().access();
    }

    @Test
    @DisplayName("Успешное изменение пользовательских данных")
    void shouldSuccessfullyUpdateUserInfo() {
        UserInfoResponseModel user = helper.getUserInformation(token);
        String updatedUsername = TestDataGenerator.getUserName();

        UserInfoResponseModel updateUser = step("Отправление запроса на изменение данных", () ->
                api.userApiClient
                        .updateUser(token, new UserUpdateRequestModel(
                                updatedUsername,
                                firstName,
                                lastName,
                                email
                        ))
                        .then()
                        .spec(successGetUserInfoResponseSpec)
                        .extract()
                        .as(UserInfoResponseModel.class)
        );

        step("Проверка, что все поля изменены", () -> {
            assertThat(updateUser.username()).isEqualTo(updatedUsername);
            assertThat(updateUser.firstName()).isEqualTo(firstName);
            assertThat(updateUser.lastName()).isEqualTo(lastName);
            assertThat(updateUser.email()).isEqualTo(email);

            assertThat(user.username()).isNotEqualTo(updateUser.username());
            assertThat(user.firstName()).isNotEqualTo(updateUser.firstName());
            assertThat(user.lastName()).isNotEqualTo(updateUser.lastName());
            assertThat(user.email()).isNotEqualTo(updateUser.email());
        });
    }

    @Test
    @DisplayName("Ошибка, при изменения данных с null значениями")
    void shouldReturnExceptionWithoutRequiredField() {
        UserInfoResponseModel user = helper.getUserInformation(token);

        UserUpdateValidationErrorResponseModel response = step("Отправление запроса на обновление данных с пустыми значениями", () ->
                api.userApiClient
                        .updateUser(token, new UserUpdateRequestModel(
                                user.username(),
                                null,
                                lastName,
                                email
                        ))
                        .then()
                        .spec(validationErrorUpdateUserResponseSpec)
                        .extract()
                        .as(UserUpdateValidationErrorResponseModel.class)
        );

        step("Проверка результата", () ->
                assertThat(response.firstName().getFirst())
                        .isEqualTo(requiredFieldNorBeNullText)
        );
    }

    @Test
    @DisplayName("Ошибка, при измении невалидной почты")
    void shouldReturnExceptionWithInvalidEmail() {
        UserUpdateValidationErrorResponseModel response = step("Отправление запроса на изменение почты с невалидным значением", () ->
                api.userApiClient
                        .updateUser(token, new UserUpdateRequestModel(
                                userName,
                                firstName,
                                lastName,
                                "email"
                        ))
                        .then()
                        .spec(validationErrorUpdateUserResponseSpec)
                        .extract()
                        .as(UserUpdateValidationErrorResponseModel.class)
        );

        step("Проверка результата", () ->
                assertThat(response.email().getFirst())
                        .isEqualTo(invalidEmailText)
        );
    }

    @Test
    @DisplayName("Ошибка при изменении username на уже существуюющее. Поле должно быть уникальным")
    void shouldReturnExceptionWithAlreadyExistsUsername() {
        UserUpdateValidationErrorResponseModel response = step("Отправление запроса на изменение данных с неуникальным username", () ->
                api.userApiClient
                        .updateUser(token, new UserUpdateRequestModel(
                                "638bab02-1adb-4063-8d95-858f144d8bf4",
                                firstName,
                                lastName,
                                email
                        ))
                        .then()
                        .spec(validationErrorUpdateUserResponseSpec)
                        .extract()
                        .as(UserUpdateValidationErrorResponseModel.class)
        );

        step("Проверка ошибки", () -> {
            assertThat(response.username().getFirst())
                    .isEqualTo(alreadyExistsUserText);
        });
    }
}
