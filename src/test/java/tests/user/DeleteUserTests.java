package tests.user;

import models.login.UserAccessDataResponseModel;
import models.registration.UserCredentialsModel;
import models.user.InvalidTokenResponseModel;
import org.junit.jupiter.api.Test;
import tests.BaseTest;

import java.util.UUID;

import static data.TestData.*;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static specs.AuthSpec.badRequestResponseSpec;
import static specs.RegistrationSpec.successRegistrationResponseSpec;
import static specs.UserSpec.*;


public class DeleteUserTests extends BaseTest {

    @Test
    void shouldSuccessfullyDeleteUser() {
        UserCredentialsModel userCredentials = new UserCredentialsModel(userName, password);
        api.userApiClient
                .sendRegistrationResponse(userCredentials)
                .then()
                .spec(successRegistrationResponseSpec);

        UserAccessDataResponseModel tokens = api.authApiClient
                .login(userCredentials)
                .then()
                .extract()
                .as(UserAccessDataResponseModel.class);

        api.userApiClient
                .deleteUser(tokens.access())
                .then()
                .spec(noContentResponseSpec);
    }


    @Test
    void shouldHaveErrorAuthorizationWithInvalidToken() {
        InvalidTokenResponseModel response = api.userApiClient
                .deleteUser(UUID.randomUUID().toString())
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
    void shouldReturnNotFoundWhenUserDoesNotExist() {
        InvalidTokenResponseModel response = api.userApiClient
                .deleteUser("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9." +
                        "eyJ0b2tlbl90eXBlIjoiYWNjZXNzIiwiZXhwIjoxNzk4NDU0MTIzLCJpYXQ" +
                        "iOjE3OTc4NDkzMjMsImp0aSI6ImQwMjMwNjVmYTE3MzRmYWU4ZWFhZTQ5Ym" +
                        "M1MjY1NmRiIiwidXNlcl9pZCI6MTQ1NTZ9.HxWSOGoKogC8_nSkfKQ_EZOdd2uslgqYsxeAMPOvGYc")
                .then()
                .spec(badRequestResponseSpec)
                .extract()
                .as(InvalidTokenResponseModel.class);

        assertThat(response.code()).isEqualTo(userNotFoundCode);
        assertThat(response.detail()).isEqualTo(userNotFoundText);
    }

}
