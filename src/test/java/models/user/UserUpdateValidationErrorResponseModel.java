package models.user;

import java.util.List;

public record UserUpdateValidationErrorResponseModel(
        List<String> username,
        List<String> firstName,
        List<String> lasName,
        List<String> email
) {
}
