package helpers;

import api.ApiClient;
import data.TestDataGenerator;
import models.login.UserAccessDataResponseModel;
import models.registration.request.UserCredentialsModel;
import models.registration.response.UserInfoResponseModel;
import models.user.RegisteredUser;
import models.user.TestUser;

import static io.qameta.allure.Allure.step;
import static specs.AuthSpec.successLoginResponseSpec;
import static specs.RegistrationSpec.successRegistrationResponseSpec;
import static specs.UserSpec.successGetUserInfoResponseSpec;

public class TestUserHelper {

    private final ApiClient api;

    public TestUserHelper(ApiClient api) {
        this.api = api;
    }

    public RegisteredUser registerUser() {
        UserCredentialsModel credentials = new UserCredentialsModel(
                TestDataGenerator.getUserName(),
                TestDataGenerator.getPassword()
        );

        UserInfoResponseModel user = step("Регистрация пользователя", () ->
                api.userApiClient
                        .sendRegistrationResponse(credentials)
                        .then()
                        .spec(successRegistrationResponseSpec)
                        .extract()
                        .as(UserInfoResponseModel.class)
        );

        return new RegisteredUser(credentials, user);
    }

    public TestUser createAuthorizedUser() {
        RegisteredUser user = registerUser();

        UserAccessDataResponseModel tokens = step("Авторизация пользователя и получение токена", () ->
                api.authApiClient
                        .login(user.credentials())
                        .then()
                        .spec(successLoginResponseSpec)
                        .extract()
                        .as(UserAccessDataResponseModel.class)
        );

        return new TestUser(user.credentials(), user.user(), tokens);
    }

    public UserInfoResponseModel getUserInformation(String token) {
        return step("Выполненеие запроса get и получение пользовательских данных", () ->
                api.userApiClient
                        .getUser(token)
                        .then()
                        .spec(successGetUserInfoResponseSpec)
                        .extract()
                        .as(UserInfoResponseModel.class)
        );
    }
}
