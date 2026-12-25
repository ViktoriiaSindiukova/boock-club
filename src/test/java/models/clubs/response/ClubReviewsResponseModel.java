package models.clubs.response;

import java.util.List;

public record ClubReviewsResponseModel(
        Integer count,
        String next,
        String previous,
        List<ClubReviewModel> results
) {
}
