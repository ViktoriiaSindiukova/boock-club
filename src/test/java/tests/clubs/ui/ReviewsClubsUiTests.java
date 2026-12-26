package tests.clubs.ui;

import models.clubs.request.CreateClubRequestModel;
import models.clubs.request.CreateClubReviewRequestModel;
import models.clubs.response.ClubResponseModel;
import models.user.TestUser;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.BasePage;
import pages.clubs.components.ClubCardComponent;
import pages.clubs.components.ReviewCardComponent;
import tests.BaseUiTest;

import static com.codeborne.selenide.Selenide.confirm;
import static data.TestDataGenerator.*;
import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Отзывы к книжным клубам [UI]")
public class ReviewsClubsUiTests extends BaseUiTest {

    static TestUser user;
    ClubResponseModel club;

    @BeforeAll
    static void getUser() {
        user = helper.createAuthorizedUser();
    }

    @BeforeEach
    void createClub() {
        CreateClubRequestModel data = getBoockClub();
        club = clubHelper.createClub(user.tokens().access(), data);

        BasePage.setSession(
                user.user(),
                user.tokens().access(),
                user.tokens().refresh()
        );
    }

    @Test
    @DisplayName("Успешное создание отзыва")
    void shouldSuccessfullyCreateReview() {
        CreateClubReviewRequestModel review = getReviewForClub();
        ClubCardComponent club = mainPage.getFirstClub();
        club.joinToClub();

        clubPage.waitForPageLoaded();
        clubPage.clickAddReviewButton();
        clubPage.getReviewComponent().fillOutTheFormAndSave(review);

        ReviewCardComponent createdReview = clubPage.getReview();

        step("Проверяем поля отзыва", () -> {
            assertThat(createdReview.getReviewerName())
                    .isEqualTo(user.user().username());

            assertThat(createdReview.getReadPages())
                    .isEqualTo(review.readPages() + " стр.");

            assertThat(createdReview.getReviewText())
                    .isEqualTo(review.review());
        });
    }

    @Test
    @DisplayName("Ошибка обновления отзыва. Нельзя создать отзыв без оценки")
    void shouldNotCreateReviewWithoutAssessment() {
        CreateClubReviewRequestModel review = createReview();
        clubHelper.createReview(user.tokens().access(), review);
        mainPage.clickMyJoiningClubsButton();

        ClubCardComponent clubCard = mainPage.getClubByTitle(club.bookTitle());
        clubCard.openClubPage();

        clubPage.waitForPageLoaded();
        clubPage.getReview().clickToEditReviewButton();
        clubPage.getReviewComponent().setEmptyValueInAssessmentAndSave();

        String error = clubPage.getReviewComponent().getError();
        step("Проверяем ошибку", () ->
                assertThat(error).isEqualTo("Ошибка при обновлении отзыва")
        );
    }

    @Test
    @DisplayName("Успешное удаление отзыва")
    void shouldSuccessfullyDeleteReview() {
        CreateClubReviewRequestModel review = createReview();
        clubHelper.createReview(user.tokens().access(), review);
        mainPage.clickMyJoiningClubsButton();

        ClubCardComponent clubCard = mainPage.getClubByTitle(club.bookTitle());
        clubCard.openClubPage();

        clubPage.waitForPageLoaded();
        clubPage.getReview().clickToDeleteReviewButton();

        step("Подтверждаем удаление отзыва", () ->
                confirm()
        );

        step("Проверяем, что отзыв неотображается", clubPage::reviewIsDeleted);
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
