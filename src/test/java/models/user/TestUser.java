package models.user;

import models.login.UserAccessDataResponseModel;
import models.registration.request.UserCredentialsModel;
import models.registration.response.UserInfoResponseModel;

public record TestUser(
        UserCredentialsModel credentials,
        UserInfoResponseModel user,
        UserAccessDataResponseModel tokens
) {
}
