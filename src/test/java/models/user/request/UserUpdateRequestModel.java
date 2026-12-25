package models.user.request;

public record UserUpdateRequestModel(
        String username,
        String firstName,
        String lastName,
        String email
) {
}
