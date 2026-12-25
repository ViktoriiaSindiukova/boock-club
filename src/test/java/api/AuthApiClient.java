package api;

import io.restassured.response.Response;
import models.logout.LogoutRequestModel;
import models.registration.request.UserCredentialsModel;

import static io.restassured.RestAssured.given;
import static specs.BaseSpec.baseRequestSpec;

public class AuthApiClient {

    public Response login(UserCredentialsModel data) {
        return given()
                .spec(baseRequestSpec)
                .body(data)
                .when()
                .post("/auth/token/");

    }

    public Response logout(LogoutRequestModel data) {
        return given()
                .spec(baseRequestSpec)
                .body(data)
                .when()
                .post("/auth/logout/");
    }

    public Response logout(String data) {
        return given()
                .spec(baseRequestSpec)
                .body(data)
                .when()
                .post("/auth/logout/");
    }
}
