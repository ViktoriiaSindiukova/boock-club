package models;

import models.registration.response.UserInfoResponseModel;

public record LocalStorageAuthRequestBody(
        UserInfoResponseModel userModel,
        String accessToken,
        String refreshToken,
        boolean isAuthenticated
) {
}
