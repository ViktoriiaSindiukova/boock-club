package helpers;

import api.ApiClient;
import models.clubs.response.ClubResponseModel;
import models.clubs.response.ClubReviewModel;
import models.clubs.request.CreateClubRequestModel;
import models.clubs.request.CreateClubReviewRequestModel;

import static io.qameta.allure.Allure.step;
import static specs.ClubReviewsSpec.successfulCreateReviewResponseSpec;
import static specs.ClubSpec.successfulCreateClubResponseSpec;

public class TestClubHelper {

    private final ApiClient api;

    public TestClubHelper(ApiClient api) {
        this.api = api;
    }

    public ClubResponseModel createClub(String token, CreateClubRequestModel data) {
        return step("Отправление post запроса на создание нового клуба", () ->
                api.clubApiClient
                        .createClub(token, data)
                        .then()
                        .spec(successfulCreateClubResponseSpec)
                        .extract().as(ClubResponseModel.class)
        );
    }

    public ClubReviewModel createReview(String token, CreateClubReviewRequestModel review) {
        return step("Создание и отправлние отзыва", () ->
                        api.clubApiClient
                                .createReview(token, review)
                                .then()
                                .spec(successfulCreateReviewResponseSpec)
                                .extract()
                                .as(ClubReviewModel.class)
                );
    }
}
