package models.registration.response;

import java.util.List;

public record UserValidationErrorResponseModel(
        List<String> username,
        List<String> password
){
}
