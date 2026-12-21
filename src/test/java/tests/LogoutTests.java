package tests;

import models.login.BadRequestResponseModel;
import models.logout.LogoutRequestModel;
import models.registration.UserCredentialsModel;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static data.TestData.*;
import static org.assertj.core.api.Assertions.assertThat;
import static specs.AuthSpec.*;
import static specs.RegistrationSpec.successRegistrationResponseSpec;

public class LogoutTests extends BaseTest {

    static UserCredentialsModel userCredentials;

    @BeforeAll
    static void createTestUser() {
        userCredentials = new UserCredentialsModel(userName, password);

        api.userApiClient
                .sendRegistrationResponse(userCredentials)
                .then()
                .spec(successRegistrationResponseSpec);
    }

    @Test
    void shouldSuccessfullyLogout() {
        String refresh = api.authApiClient
                .login(userCredentials)
                .then()
                .extract()
                .path("refresh");

        api.authApiClient
                .logout(new LogoutRequestModel(refresh))
                .then()
                .spec(successLogoutResponseSpec);
    }

    @Test
    void shouldReturnExceptionWithInvalidContentType() {
        String refresh = api.authApiClient
                .login(userCredentials)
                .then()
                .extract()
                .path("refresh");

        BadRequestResponseModel errorLoginModel = api.authApiClient
                .logout(refresh)
                .then()
                .spec(invalidContentTypeLogoutResponseSpec)
                .extract()
                .as(BadRequestResponseModel.class);

        assertThat(errorLoginModel.detail()).isEqualTo(invalidContentTypeErrorText);
    }

    @Test
    void shouldReturnExceptionWithInvalidToken() {
        BadRequestResponseModel errorLoginModel = api.authApiClient
                .logout(new LogoutRequestModel("token"))
                .then()
                .spec(badRequestResponseSpec)
                .extract()
                .as(BadRequestResponseModel.class);

        assertThat(errorLoginModel.detail()).isEqualTo(invalidTokenText);
        assertThat(errorLoginModel.code()).isEqualTo(invalidTokenCode);
    }
}
