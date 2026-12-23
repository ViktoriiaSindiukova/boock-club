package helpers;

import api.ApiClient;
import models.clubs.ClubResponseModel;
import models.clubs.CreateClubRequestModel;

import static io.qameta.allure.Allure.step;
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
}
