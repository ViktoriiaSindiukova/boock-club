package models.user.response;

import java.util.List;

public record InvalidTokenResponseModel (
        String detail,
        String code,
        List<TokenErrorMessageModel> messages
) {
    public record TokenErrorMessageModel(
            String tokenClass,
            String tokenType,
            String message
    ){}
}
