package models.user;

import models.login.UserAccessDataResponseModel;
import models.registration.UserCredentialsModel;
import models.registration.UserInfoResponseModel;

public record TestUser(
        UserCredentialsModel credentials,
        UserInfoResponseModel user,
        UserAccessDataResponseModel tokens
) {
}
