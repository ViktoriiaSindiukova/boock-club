package specs;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.filter.log.LogDetail.ALL;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.anEmptyMap;
import static org.hamcrest.Matchers.notNullValue;

public class AuthSpec {

    public static ResponseSpecification successLoginResponseSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(200)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/login/UserSuccessLoginResponse.json"
            ))
            .expectBody("refresh", notNullValue())
            .expectBody("access", notNullValue())
            .build();

    public static ResponseSpecification badRequestResponseSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(401)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/login/BadRequestErrorResponse.json"
            ))
            .expectBody("detail", notNullValue())
            .build();

    public static ResponseSpecification successLogoutResponseSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(200)
            .expectBody("$", anEmptyMap())
            .build();

    public static ResponseSpecification invalidContentTypeLogoutResponseSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(400)
            .expectBody("detail", notNullValue())
            .build();

}
