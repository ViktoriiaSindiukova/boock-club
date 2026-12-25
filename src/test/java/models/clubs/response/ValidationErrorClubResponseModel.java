package models.clubs.response;

import java.util.List;

public record ValidationErrorClubResponseModel(
        List<String> bookTitle,
        List<String> bookAuthors,
        List<String> publicationYear,
        List<String> description,
        List<String> telegramChatLink
) {
}
