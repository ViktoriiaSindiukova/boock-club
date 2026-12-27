package specs;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.filter.log.LogDetail.ALL;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class ClubReviewsSpec {

    public static ResponseSpecification successfulGetClubReviewsResponseSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(200)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/club/ClubReviewsResponseSchema.json"
            ))
            .build();

    public static ResponseSpecification successfulGetClubReviewResponseSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(200)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/club/ClubReviewResponseSchema.json"
            ))
            .build();

    public static ResponseSpecification successfulCreateReviewResponseSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(201)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/club/ClubReviewResponseSchema.json"
            ))
            .build();

    public static ResponseSpecification successfulUpdateReviewResponseSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(200)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/club/ClubReviewResponseSchema.json"
            ))
            .build();

    public static ResponseSpecification noMatchesBookReviewResponseSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(404)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/login/BadRequestErrorResponse.json"
            ))
            .build();
}
