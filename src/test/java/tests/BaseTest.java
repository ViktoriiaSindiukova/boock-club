package tests;

import api.ApiClient;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import tests.helpers.TestUserHelper;

public class BaseTest {

    protected static final ApiClient api = new ApiClient();
    protected static final TestUserHelper helper = new TestUserHelper(api);

    @BeforeAll
    public static void setUp() {
        RestAssured.baseURI = "https://book-club.qa.guru";
    }
}
