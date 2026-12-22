package models.user;

import models.registration.UserCredentialsModel;
import models.registration.UserInfoResponseModel;

public record RegisteredUser(
        UserCredentialsModel credentials,
        UserInfoResponseModel user
) {
}
