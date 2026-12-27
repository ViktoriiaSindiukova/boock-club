package api;

import io.restassured.response.Response;
import models.clubs.request.CreateClubRequestModel;
import models.clubs.request.CreateClubReviewRequestModel;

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

    public Response getReviewByClubId(Integer id) {
        return given()
                .spec(baseRequestSpec)
                .when()
                .get("/clubs/reviews/?club=" + id);

    }

    public Response getReviewById(Integer id) {
        return given()
                .spec(baseRequestSpec)
                .when()
                .get("/clubs/reviews/" + id + "/");

    }


    public Response createReview(String accessToken, CreateClubReviewRequestModel review) {
        return given()
                .spec(baseRequestSpec)
                .header("Authorization", "Bearer " + accessToken)
                .body(review)
                .when()
                .post("/clubs/reviews/");

    }

    public Response createReviewWithoutAccessToken(CreateClubReviewRequestModel review) {
        return given()
                .spec(baseRequestSpec)
                .body(review)
                .when()
                .post("/clubs/reviews/");

    }

    public Response updateReviewById(String accessToken, Integer id, Object review) {
        return given()
                .spec(baseRequestSpec)
                .header("Authorization", "Bearer " + accessToken)
                .body(review)
                .when()
                .patch("/clubs/reviews/" + id + "/");

    }

    public Response deleteReviewById(String accessToken, Integer id) {
        return given()
                .spec(baseRequestSpec)
                .header("Authorization", "Bearer " + accessToken)
                .when()
                .delete("/clubs/reviews/" + id + "/");

    }
}
