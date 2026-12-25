package models.user;

import models.registration.request.UserCredentialsModel;
import models.registration.response.UserInfoResponseModel;

public record RegisteredUser(
        UserCredentialsModel credentials,
        UserInfoResponseModel user
) {
}
