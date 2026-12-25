package tests;

import api.ApiClient;
import helpers.TestClubHelper;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import helpers.TestUserHelper;

public class BaseTest {

    protected static final ApiClient api = new ApiClient();
    protected static final TestUserHelper helper = new TestUserHelper(api);
    protected static final TestClubHelper clubHelper = new TestClubHelper(api);

    @BeforeAll
    public static void setUp() {
        RestAssured.baseURI = "https://book-club.qa.guru";
        RestAssured.basePath = "/api/v1";
    }
}
