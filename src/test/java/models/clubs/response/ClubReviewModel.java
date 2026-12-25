package models.clubs.response;

public record ClubReviewModel(
        Integer id,
        Integer club,
        ClubReviewUserModel user,
        String review,
        Integer assessment,
        Integer readPages,
        String created,
        String modified
) {
}
