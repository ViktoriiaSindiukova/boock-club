package api;

import io.restassured.response.Response;
import models.clubs.CreateClubRequestModel;

import static io.restassured.RestAssured.given;
import static specs.BaseSpec.baseRequestSpec;

public class ClubApiClient {

    public Response createClub(String accessToken, CreateClubRequestModel model) {
        return given()
                .spec(baseRequestSpec)
                .header("Authorization", "Bearer " + accessToken)
                .body(model)
                .when()
                .post("/clubs/");

    }

    public Response getClubById(String accessToken, Integer id) {
        return given()
                .spec(baseRequestSpec)
                .header("Authorization", "Bearer " + accessToken)
                .when()
                .get("/clubs/" + id + "/");

    }

    public Response updateClubById(String accessToken, Integer id, Object model) {
        return given()
                .spec(baseRequestSpec)
                .header("Authorization", "Bearer " + accessToken)
                .body(model)
                .when()
                .patch("/clubs/" + id + "/");

    }

    public Response deleteClubById(String accessToken, Integer id) {
        return given()
                .spec(baseRequestSpec)
                .header("Authorization", "Bearer " + accessToken)
                .when()
                .delete("/clubs/" + id + "/");

    }
}
