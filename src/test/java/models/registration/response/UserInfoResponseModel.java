package models.registration.response;

public record UserInfoResponseModel(
        int id,
        String username,
        String firstName,
        String lastName,
        String email,
        String remoteAddr
) {
}
