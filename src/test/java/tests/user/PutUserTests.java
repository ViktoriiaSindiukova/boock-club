package tests.user;

import models.login.UserAccessDataResponseModel;
import models.registration.UserCredentialsModel;
import models.registration.UserInfoResponseModel;
import models.user.UserUpdateRequestModel;
import models.user.UserUpdateValidationErrorResponseModel;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import tests.BaseTest;

import static data.TestData.*;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static specs.RegistrationSpec.successRegistrationResponseSpec;
import static specs.UserSpec.successGetUserInfoResponseSpec;
import static specs.UserSpec.validationErrorUpdateUserResponseSpec;

public class PutUserTests extends BaseTest {

    static UserInfoResponseModel userRegistrationResponse;
    static UserCredentialsModel userCredentials;
    static UserAccessDataResponseModel tokens;

    @BeforeAll
    static void authorize() {
        userCredentials = new UserCredentialsModel(userName, password);

        userRegistrationResponse = api.userApiClient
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
    void shouldSuccessfullyUpdateUserInfo() {
       UserInfoResponseModel response = api.userApiClient
                .updateUser(tokens.access(), new UserUpdateRequestModel(
                        userCredentials.username(),
                        firstName,
                        lastName,
                        email
                ))
                .then()
                .spec(successGetUserInfoResponseSpec)
                .extract()
                .as(UserInfoResponseModel.class);

        assertThat(response.id()).isGreaterThan(0);
        assertThat(response.username()).isEqualTo(userName);
        assertThat(response.firstName()).isEqualTo(firstName);
        assertThat(response.lastName()).isEqualTo(lastName);
        assertThat(response.email()).isEqualTo(email);
        assertThat(response.remoteAddr()).matches(registrationIPRegexp);
    }

    @Test
    void shouldReturnExceptionWithoutRequiredField() {
        UserUpdateValidationErrorResponseModel response = api.userApiClient
                .updateUser(tokens.access(), new UserUpdateRequestModel(
                        userCredentials.username(),
                        null,
                        lastName,
                        email
                ))
                .then()
                .spec(validationErrorUpdateUserResponseSpec)
                .extract()
                .as(UserUpdateValidationErrorResponseModel.class);

        assertThat(response.firstName().getFirst())
                .isEqualTo(requiredFieldNorBeNullText);
    }

    @Test
    void shouldReturnExceptionWithInvalidEmail() {
        UserUpdateValidationErrorResponseModel response = api.userApiClient
                .updateUser(tokens.access(), new UserUpdateRequestModel(
                        userCredentials.username(),
                        firstName,
                        lastName,
                        "email"
                ))
                .then()
                .spec(validationErrorUpdateUserResponseSpec)
                .extract()
                .as(UserUpdateValidationErrorResponseModel.class);

        assertThat(response.email().getFirst())
                .isEqualTo(invalidEmailText);
    }

    @Test
    void shouldReturnExceptionWithAlreadyExistsUsername() {
    UserUpdateValidationErrorResponseModel response = api.userApiClient
                .updateUser(tokens.access(), new UserUpdateRequestModel(
                        "638bab02-1adb-4063-8d95-858f144d8bf4",
                        firstName,
                        lastName,
                        email
                ))
                .then()
                .spec(validationErrorUpdateUserResponseSpec)
                .extract()
                .as(UserUpdateValidationErrorResponseModel.class);

        assertThat(response.username().getFirst())
                .isEqualTo(alreadyExistsUserText);
    }
}
