package tests;

import models.login.BadRequestResponseModel;
import models.login.UserAccessDataResponseModel;
import models.registration.UserCredentialsModel;
import models.registration.UserInfoResponseModel;
import models.registration.UserValidationErrorResponseModel;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import static data.TestData.*;
import static io.restassured.path.json.JsonPath.from;
import static org.assertj.core.api.Assertions.assertThat;
import static specs.AuthSpec.badRequestResponseSpec;
import static specs.AuthSpec.successLoginResponseSpec;
import static specs.RegistrationSpec.*;

public class LoginTests extends BaseTest {

    static UserInfoResponseModel userRegistrationResponse;
    static UserCredentialsModel userCredentials;


    @BeforeAll
    static void createTestUser() {
        userCredentials = new UserCredentialsModel(userName, password);

        userRegistrationResponse = api.userApiClient
                .sendRegistrationResponse(userCredentials)
                .then()
                .spec(successRegistrationResponseSpec)
                .extract()
                .as(UserInfoResponseModel.class);
    }

    @Test
    void shouldSuccessfullyAuthorize() {
        UserAccessDataResponseModel response = api.authApiClient
                .login(userCredentials)
                .then()
                .spec(successLoginResponseSpec)
                .extract()
                .as(UserAccessDataResponseModel.class);

        String accessPayload = decodePayload(response.access());
        String refreshPayload = decodePayload(response.refresh());

        assertThat(from(accessPayload).getString("token_type"))
                .isEqualTo("access");

        assertThat(from(refreshPayload).getString("token_type"))
                .isEqualTo("refresh");

        assertThat(from(accessPayload).getInt("user_id"))
                .isEqualTo(userRegistrationResponse.id());

        assertThat(from(refreshPayload).getInt("user_id"))
                .isEqualTo(userRegistrationResponse.id());
    }

    @Test
    void shouldHaveExceptionWhitWrongPassword() {
       BadRequestResponseModel errorLoginModel = api.authApiClient
                .login(new UserCredentialsModel(userCredentials.username(), "password"))
                .then()
                .spec(badRequestResponseSpec)
                .extract()
                .as(BadRequestResponseModel.class);

        assertThat(errorLoginModel.detail()).isEqualTo(wrongUsernameOrPasswordText);
    }

    @Test
    void shouldHaveExceptionWithoutCredentials() {
        UserValidationErrorResponseModel response = api.authApiClient
                .login(new UserCredentialsModel(null, null))
                .then()
                .spec(validationErrorResponseSpec)
                .extract()
                .as(UserValidationErrorResponseModel.class);

        assertThat(response.username().getFirst()).isEqualTo(requiredFieldNorBeNullText);
        assertThat(response.password().getFirst()).isEqualTo(requiredFieldNorBeNullText);
    }

    private String decodePayload(String token) {
        String[] parts = token.split("\\.");
        byte[] decodedBytes = Base64.getUrlDecoder().decode(parts[1]);

        return new String(decodedBytes, StandardCharsets.UTF_8);
    }
}
