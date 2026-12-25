package api;

import io.restassured.response.Response;
import models.registration.request.UserCredentialsModel;
import models.user.request.UserUpdateRequestModel;

import static io.restassured.RestAssured.given;
import static specs.BaseSpec.baseRequestSpec;

public class UserApiClient {

    public Response sendRegistrationResponse(UserCredentialsModel data) {
        return given()
                .spec(baseRequestSpec)
                .body(data)
                .when()
                .post("/users/register/");
    }

    public Response getUser(String accessToken) {
        return given()
                .spec(baseRequestSpec)
                .header("Authorization", "Bearer " + accessToken)
                .when()
                .get("/users/me/");
    }

    public Response getUser() {
        return given()
                .spec(baseRequestSpec)
                .when()
                .get("/users/me/");
    }

    public Response updateUser(String accessToken, UserUpdateRequestModel data) {
        return given()
                .spec(baseRequestSpec)
                .header("Authorization", "Bearer " + accessToken)
                .body(data)
                .when()
                .put("/users/me/");
    }

    public Response updateUserInfo(String accessToken, UserUpdateRequestModel data) {
        return given()
                .spec(baseRequestSpec)
                .header("Authorization", "Bearer " + accessToken)
                .body(data)
                .when()
                .patch("/users/me/");
    }

    public Response updateUserInfo(String accessToken, Object data) {
        return given()
                .spec(baseRequestSpec)
                .header("Authorization", "Bearer " + accessToken)
                .body(data)
                .when()
                .patch("/users/me/");
    }

    public Response deleteUser(String accessToken) {
        return given()
                .spec(baseRequestSpec)
                .header("Authorization", "Bearer " + accessToken)
                .when()
                .delete("/users/me/");
    }

}
