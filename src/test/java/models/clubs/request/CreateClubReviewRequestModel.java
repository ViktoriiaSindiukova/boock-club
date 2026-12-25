package models.clubs.request;

public record CreateClubReviewRequestModel(
        Integer club,
        String review,
        Integer assessment,
        Integer readPages
) {
}
