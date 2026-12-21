package tests.user;

import models.login.UserAccessDataResponseModel;
import models.registration.UserCredentialsModel;
import models.registration.UserInfoResponseModel;
import models.user.UserUpdateRequestModel;
import models.user.UserUpdateValidationErrorResponseModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tests.BaseTest;

import java.util.Map;
import java.util.UUID;

import static data.TestData.*;
import static data.TestData.email;
import static data.TestData.firstName;
import static data.TestData.lastName;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static specs.RegistrationSpec.successRegistrationResponseSpec;
import static specs.UserSpec.successGetUserInfoResponseSpec;
import static specs.UserSpec.validationErrorUpdateUserResponseSpec;

public class PatchUserTests extends BaseTest {

    static UserCredentialsModel userCredentials;
    static UserAccessDataResponseModel tokens;

    @BeforeEach
    void authorize() {
        userCredentials = new UserCredentialsModel(userName, password);

        api.userApiClient
                .sendRegistrationResponse(userCredentials)
                .then()
                .spec(successRegistrationResponseSpec)
                .extract()
                .as(UserInfoResponseModel.class);

        tokens = api.authApiClient
                .login(userCredentials)
                .then()
                .extract()
                .as(UserAccessDataResponseModel.class);
    }

    @Test
    void shouldSuccessfullyUpdateAllFields() {
        UserInfoResponseModel user = api.userApiClient
                .getUser(tokens.access())
                .then()
                .extract()
                .as(UserInfoResponseModel.class);

        UserInfoResponseModel updateUser = api.userApiClient
                .updateUserInfo(tokens.access(), new UserUpdateRequestModel(
                        UUID.randomUUID().toString(),
                        firstName,
                        lastName,
                        email
                ))
                .then()
                .spec(successGetUserInfoResponseSpec)
                .extract()
                .as(UserInfoResponseModel.class);

        assertThat(user.username()).isNotEqualTo(updateUser.username());
        assertThat(user.firstName()).isNotEqualTo(updateUser.firstName());
        assertThat(user.lastName()).isNotEqualTo(updateUser.lastName());
        assertThat(user.email()).isNotEqualTo(updateUser.email());
    }

    @Test
    void shouldUpdateOneField() {
        UserInfoResponseModel user = api.userApiClient
                .getUser(tokens.access())
                .then()
                .extract()
                .as(UserInfoResponseModel.class);

        UserInfoResponseModel updateUser = api.userApiClient
                .updateUserInfo(tokens.access(), Map.of("lastName", lastName))
                .then()
                .spec(successGetUserInfoResponseSpec)
                .extract()
                .as(UserInfoResponseModel.class);

        assertThat(user.lastName()).isNotEqualTo(updateUser.lastName());
        assertThat(updateUser.lastName()).isEqualTo(lastName);
    }

    @Test
    void shouldReturnErrorWithNullValue() {
        UserUpdateValidationErrorResponseModel updateUser = api.userApiClient
                .updateUserInfo(tokens.access(), Map.of("lastName", null))
                .then()
                .spec(validationErrorUpdateUserResponseSpec)
                .extract()
                .as(UserUpdateValidationErrorResponseModel.class);

        assertThat(updateUser.lasName().getFirst()).isEqualTo(requiredFieldNorBeNullText);
    }
}
