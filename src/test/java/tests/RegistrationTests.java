package tests;

import models.registration.UserValidationErrorResponseModel;
import models.registration.UserCredentialsModel;
import models.registration.UserInfoResponseModel;
import org.junit.jupiter.api.Test;

import static data.TestData.*;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static specs.RegistrationSpec.*;

public class RegistrationTests extends BaseTest {

    @Test
    void shouldSuccessfulRegistrationNewUser() {
        UserCredentialsModel data = new UserCredentialsModel(userName, password);

        UserInfoResponseModel response = api.userApiClient
                .sendRegistrationResponse(data)
                .then()
                .spec(successRegistrationResponseSpec)
                .extract()
                .as(UserInfoResponseModel.class);

        assertThat(response.id()).isGreaterThan(0);
        assertThat(response.username()).isEqualTo(userName);
        assertThat(response.remoteAddr()).matches(registrationIPRegexp);
    }

    @Test
    void shouldReturnErrorWhenRegisteringExistingUser() {
        UserCredentialsModel data = new UserCredentialsModel(userName, password);

        api.userApiClient.sendRegistrationResponse(data)
                .then()
                .spec(successRegistrationResponseSpec);

        UserValidationErrorResponseModel secondRegistration = getValidationErrorResponse(data);

        assertThat(secondRegistration.username().getFirst())
                .isEqualTo(alreadyExistsUserText);
    }

    @Test
    void shouldReturnErrorWithoutRequiredFields() {
        UserCredentialsModel data = new UserCredentialsModel(null, null);

        UserValidationErrorResponseModel response = getValidationErrorResponse(data);

        assertThat(response.username().getFirst())
                .isEqualTo(requiredFieldNorBeNullText);
        assertThat(response.password().getFirst())
                .isEqualTo(requiredFieldNorBeNullText);
    }

    @Test
    void shouldReturnErrorWithoutPassword() {
        UserCredentialsModel data = new UserCredentialsModel(userName, null);

        UserValidationErrorResponseModel response = getValidationErrorResponse(data);

        assertThat(response.password().getFirst())
                .isEqualTo(requiredFieldNorBeNullText);
    }

    @Test
    void shouldReturnErrorWithoutUsername() {
        UserCredentialsModel data = new UserCredentialsModel(null, password);

        UserValidationErrorResponseModel response = getValidationErrorResponse(data);

        assertThat(response.username().getFirst())
                .isEqualTo(requiredFieldNorBeNullText);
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
