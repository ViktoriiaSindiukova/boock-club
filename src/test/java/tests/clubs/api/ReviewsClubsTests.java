package tests.clubs.api;

import data.TestDataGenerator;
import models.clubs.request.CreateClubRequestModel;
import models.clubs.request.CreateClubReviewRequestModel;
import models.clubs.response.ClubResponseModel;
import models.clubs.response.ClubReviewModel;
import models.clubs.response.ClubReviewsResponseModel;
import models.login.BadRequestResponseModel;
import models.user.TestUser;
import org.assertj.core.api.AssertionsForClassTypes;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tests.BaseTest;

import java.util.Map;

import static data.TestData.*;
import static data.TestDataGenerator.getBoockClub;
import static data.TestDataGenerator.getReview;
import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.Assertions.assertThat;
import static specs.AuthSpec.badRequestResponseSpec;
import static specs.ClubReviewsSpec.*;
import static specs.UserSpec.noContentResponseSpec;

@DisplayName("Отзывы к книжным клубам")
public class ReviewsClubsTests extends BaseTest {

    static TestUser user;
    ClubResponseModel club;

    @BeforeAll
    static void createUserAndClub() {
        user = helper.createAuthorizedUser();
    }

    @BeforeEach
    void createClub() {
        CreateClubRequestModel data = getBoockClub();
        club = clubHelper.createClub(user.tokens().access(), data);
    }

    @Test
    @DisplayName("Успешное создание отзыва")
    void shouldSuccessfullyCreateReview() {
        CreateClubReviewRequestModel review = createReview();
        ClubReviewModel reviewResponse = clubHelper.createReview(user.tokens().access(), review);

        step("Проверка ответа", () -> {
            assertThat(reviewResponse.club()).isEqualTo(club.id());
            assertThat(reviewResponse.review()).isEqualTo(review.review());
            assertThat(reviewResponse.readPages()).isEqualTo(review.readPages());
            assertThat(reviewResponse.user().id()).isEqualTo(user.user().id());
        });
    }

    @Test
    @DisplayName("Ошибка создания отзыва без передачи токена доступа")
    void shouldReturnErrorWithoutAccessToken() {
        CreateClubReviewRequestModel review = createReview();
        BadRequestResponseModel response = step("Отправление запроса на создание отзыва без токена", () ->
                api.clubApiClient
                        .createReviewWithoutAccessToken(review)
                        .then()
                        .spec(badRequestResponseSpec)
                        .extract()
                        .as(BadRequestResponseModel.class)
        );

        step("Проверка ответа", () ->
                AssertionsForClassTypes.assertThat(response.detail()).isEqualTo(authenticationErrorText)
        );
    }

    @Test
    @DisplayName("Успешное получение отзывов о клубе")
    void shouldSuccessfullyGetReviewsByClubId() {
        CreateClubReviewRequestModel review = createReview();
        clubHelper.createReview(user.tokens().access(), review);

        ClubReviewsResponseModel reviewsResponse = step("Получение отзыва", () ->
                api.clubApiClient
                        .getReviewByClubId(club.id())
                        .then()
                        .spec(successfulGetClubReviewsResponseSpec)
                        .extract().as(ClubReviewsResponseModel.class)
        );

        step("Проверка отзыва на соотвествие", () -> {
            assertThat(reviewsResponse.results()).isNotEmpty();
            assertThat(reviewsResponse.results().getFirst().club()).isEqualTo(club.id());
            assertThat(reviewsResponse.results().getFirst().review()).isEqualTo(review.review());
        });
    }

    @Test
    @DisplayName("Успешное получение отзыва по id")
    void shouldSuccessfullyGetReviewsById() {
        CreateClubReviewRequestModel review = createReview();
        ClubReviewModel addedReview = clubHelper.createReview(user.tokens().access(), review);

        ClubReviewModel reviewResponse = step("Получение отзыва", () ->
                api.clubApiClient
                        .getReviewById(addedReview.id())
                        .then()
                        .spec(successfulGetClubReviewResponseSpec)
                        .extract().as(ClubReviewModel.class)
        );

        step("Проверка отзыва на соотвествие", () -> {
            assertThat(reviewResponse.club()).isEqualTo(club.id());
            assertThat(reviewResponse.assessment()).isEqualTo(addedReview.assessment());
            assertThat(reviewResponse.review()).isEqualTo(addedReview.review());
            assertThat(reviewResponse.readPages()).isEqualTo(addedReview.readPages());
            assertThat(reviewResponse.user().id()).isEqualTo(addedReview.user().id());
        });
    }

    @Test
    @DisplayName("Ошибка получения отзывов, если клуба не существует")
    void shouldReturnErrorIfClubNotExists() {
        step("Удаление клуба по id", () ->
                api.clubApiClient.deleteClubById(user.tokens().access(), club.id())
                        .then()
                        .spec(noContentResponseSpec)
        );

        BadRequestResponseModel response = step("Получение отзыва несуществующего клуба", () ->
                api.clubApiClient
                        .getReviewByClubId(club.id())
                        .then()
                        .spec(noMatchesBookReviewResponseSpec)
                        .extract()
                        .as(BadRequestResponseModel.class)
        );

        step("Проверка отзыва на соотвествие", () -> {
            assertThat(response.detail()).isEqualTo(noBookReviewMatchesText);
        });
    }

    @Test
    @DisplayName("Успешное обновление отзыва по id")
    void shouldSuccessfullyUpdateReviewById() {
        CreateClubReviewRequestModel review = createReview();
        ClubReviewModel reviewResponse = clubHelper.createReview(user.tokens().access(), review);

        ClubReviewModel updateReview = step("Обновление поля review у созданного отзыва", () ->
                api.clubApiClient
                        .updateReviewById(
                                user.tokens().access(),
                                reviewResponse.id(),
                                Map.of("review", "review")
                        )
                        .then()
                        .spec(successfulUpdateReviewResponseSpec)
                        .extract()
                        .as(ClubReviewModel.class)
        );

        step("Проверка отзыва на соотвествие", () -> {
            assertThat(updateReview.id()).isEqualTo(reviewResponse.id());
            assertThat(updateReview.club()).isEqualTo(club.id());
            assertThat(updateReview.review()).isEqualTo("review");
        });
    }

    @Test
    @DisplayName("Успешное удаление отзыва по id")
    void shouldSuccessfullyDeleteReviewById() {
        CreateClubReviewRequestModel review = createReview();
        ClubReviewModel reviewResponse = clubHelper.createReview(user.tokens().access(), review);

        step("Удаление отзыва по id", () ->
                api.clubApiClient
                        .deleteReviewById(user.tokens().access(), reviewResponse.id())
                        .then()
                        .spec(noContentResponseSpec)
        );
    }

    private CreateClubReviewRequestModel createReview() {
        return new CreateClubReviewRequestModel(
                club.id(),
                getReview(),
                5,
                123
        );
    }
}
