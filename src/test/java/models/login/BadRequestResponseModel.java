package models.login;

public record BadRequestResponseModel(
        String detail,
        String code
) {
}
