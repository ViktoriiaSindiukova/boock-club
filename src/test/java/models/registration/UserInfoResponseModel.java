package models.registration;

public record UserInfoResponseModel(
        int id,
        String username,
        String firstName,
        String lastName,
        String email,
        String remoteAddr
) {
}
