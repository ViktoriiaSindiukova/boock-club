package tests.user;

import models.registration.response.UserInfoResponseModel;
import models.user.request.UserUpdateRequestModel;
import models.user.response.UserUpdateValidationErrorResponseModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tests.BaseTest;

import java.util.HashMap;
import java.util.Map;

import static data.TestData.*;
import static data.TestData.email;
import static data.TestData.firstName;
import static data.TestData.lastName;
import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static specs.UserSpec.successGetUserInfoResponseSpec;
import static specs.UserSpec.validationErrorUpdateUserResponseSpec;

@DisplayName("Частичное изменение пользовательских данных")
public class PatchUserTests extends BaseTest {

    String token;

    @BeforeEach
    void authorize() {
        token = helper.createAuthorizedUser().tokens().access();
    }

    @Test
    @DisplayName("Успешное обновление всех данных")
    void shouldSuccessfullyUpdateAllFields() {
        UserInfoResponseModel user = helper.getUserInformation(token);

        UserInfoResponseModel updateUser = step("Выполнение запроса обновления данныхи получение ответа", () ->
                api.userApiClient
                        .updateUserInfo(token, new UserUpdateRequestModel(
                                userName,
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
            assertThat(user.username()).isNotEqualTo(updateUser.username());
            assertThat(user.firstName()).isNotEqualTo(updateUser.firstName());
            assertThat(user.lastName()).isNotEqualTo(updateUser.lastName());
            assertThat(user.email()).isNotEqualTo(updateUser.email());
        });
    }

    @Test
    @DisplayName("Успешное обновление поля lastName")
    void shouldUpdateOneField() {
        UserInfoResponseModel user = helper.getUserInformation(token);

        UserInfoResponseModel updateUser = step("Выполнение запроса на обновление lastName", () ->
                api.userApiClient
                        .updateUserInfo(token, Map.of("lastName", lastName))
                        .then()
                        .spec(successGetUserInfoResponseSpec)
                        .extract()
                        .as(UserInfoResponseModel.class)
        );

        step("Проверка, что значения поля lastName изменено", () -> {
            assertThat(user.lastName()).isNotEqualTo(updateUser.lastName());
            assertThat(updateUser.lastName()).isEqualTo(lastName);
        });
    }

    @Test
    @DisplayName("Ошибка, если поле имеет значение null")
    void shouldReturnErrorWithNullValue() {
        Map<String, Object> data = new HashMap<>();
        data.put("lastName", null);

        UserUpdateValidationErrorResponseModel updateUser = step("Выполнение запроса на обновление с пустым lsatName", () ->
                api.userApiClient
                        .updateUserInfo(token, data)
                        .then()
                        .spec(validationErrorUpdateUserResponseSpec)
                        .extract()
                        .as(UserUpdateValidationErrorResponseModel.class)
        );

        step("Проверка ответа ошибки", () -> {
            assertThat(updateUser.lastName().getFirst()).isEqualTo(requiredFieldNorBeNullText);
        });
    }
}
