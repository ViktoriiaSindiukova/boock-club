package models.user;

public record UserUpdateRequestModel(
        String username,
        String firstName,
        String lastName,
        String email
) {
}
