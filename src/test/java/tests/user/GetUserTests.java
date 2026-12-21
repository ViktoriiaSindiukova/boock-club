package tests.user;

import models.login.BadRequestResponseModel;
import models.login.UserAccessDataResponseModel;
import models.registration.UserCredentialsModel;
import models.registration.UserInfoResponseModel;
import models.user.InvalidTokenResponseModel;
import org.junit.jupiter.api.Test;
import tests.BaseTest;

import java.util.UUID;

import static data.TestData.*;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static specs.AuthSpec.badRequestResponseSpec;
import static specs.RegistrationSpec.successRegistrationResponseSpec;
import static specs.UserSpec.successGetUserInfoResponseSpec;
import static specs.UserSpec.validationTokenErrorResponseSpec;

public class GetUserTests extends BaseTest {

    @Test
    void shouldSuccessfullyGetUserInfo() {
        UserCredentialsModel userCredentials = new UserCredentialsModel(userName, password);
        api.userApiClient
                .sendRegistrationResponse(userCredentials)
                .then()
                .spec(successRegistrationResponseSpec)
                .extract()
                .as(UserInfoResponseModel.class);

        UserAccessDataResponseModel tokens = api.authApiClient
                .login(userCredentials)
                .then()
                .extract()
                .as(UserAccessDataResponseModel.class);

        UserInfoResponseModel response = api.userApiClient
                .getUser(tokens.access())
                .then()
                .spec(successGetUserInfoResponseSpec)
                .extract()
                .as(UserInfoResponseModel.class);

        assertThat(response.id()).isGreaterThan(0);
        assertThat(response.username()).isEqualTo(userName);
        assertThat(response.remoteAddr()).matches(registrationIPRegexp);
    }

    @Test
    void shouldHaveErrorAuthorizationWithInvalidToken() {
        InvalidTokenResponseModel response = api.userApiClient
                .getUser(UUID.randomUUID().toString())
                .then()
                .spec(validationTokenErrorResponseSpec)
                .extract()
                .as(InvalidTokenResponseModel.class);

        assertThat(response.code()).isEqualTo(invalidTokenCode);
        assertThat(response.messages().size()).isEqualTo(1);
        assertThat(response.messages().getFirst().message())
                .isEqualTo(invalidTokenText);
    }

    @Test
    void shouldHaveErrorAuthorizationWithoutToken() {
        BadRequestResponseModel response = api.userApiClient
                .getUser()
                .then()
                .spec(badRequestResponseSpec)
                .extract()
                .as(BadRequestResponseModel.class);

        assertThat(response.detail()).isEqualTo(authenticationErrorText);
    }
}
