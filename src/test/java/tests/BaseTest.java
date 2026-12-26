package tests;

import api.ApiClient;
import helpers.TestClubHelper;
import io.restassured.RestAssured;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import helpers.TestUserHelper;
import pages.clubs.ClubPage;
import pages.clubs.CreateClubPage;
import pages.clubs.MainPage;

import static com.codeborne.selenide.Configuration.browser;
import static com.codeborne.selenide.Configuration.browserSize;
import static com.codeborne.selenide.Configuration.baseUrl;
import static com.codeborne.selenide.Selenide.closeWebDriver;

public class BaseTest {

    protected static final ApiClient api = new ApiClient();
    protected static final TestUserHelper helper = new TestUserHelper(api);
    protected static final TestClubHelper clubHelper = new TestClubHelper(api);

    protected static final CreateClubPage createClubPage = new CreateClubPage();
    protected static final ClubPage clubPage = new ClubPage();
    protected static final MainPage mainPage = new MainPage();

    @BeforeAll
    public static void setUp() {
        RestAssured.baseURI = "https://book-club.qa.guru";
        RestAssured.basePath = "/api/v1";

        browser = System.getProperty("browser", "chrome");
        browserSize = System.getProperty("browserSize","1920x1080");
        baseUrl = System.getProperty("baseUrl", "https://book-club.qa.guru");
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }
}
