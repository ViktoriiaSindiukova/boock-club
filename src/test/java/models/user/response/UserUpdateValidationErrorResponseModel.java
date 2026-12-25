package models.user.response;

import java.util.List;

public record UserUpdateValidationErrorResponseModel(
        List<String> username,
        List<String> firstName,
        List<String> lastName,
        List<String> email
) {
}
