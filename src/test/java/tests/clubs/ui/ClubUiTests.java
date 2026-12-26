package tests.clubs.ui;

import models.clubs.request.CreateClubRequestModel;
import models.clubs.response.ClubResponseModel;
import models.user.TestUser;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.BasePage;
import pages.clubs.components.ClubCardComponent;
import tests.BaseTest;

import static com.codeborne.selenide.Selenide.confirm;
import static data.TestDataGenerator.getBoockClub;
import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Книжные клубы [UI]")
public class ClubUiTests extends BaseTest {

    static TestUser user;

    @BeforeAll
    static void getUser() {
        user = helper.createAuthorizedUser();
        BasePage.setSession(
                user.user(),
                user.tokens().access(),
                user.tokens().refresh()
        );
    }

    @Test
    @DisplayName("Успешное создание клуба")
    void shouldSuccessfullyCreateClub() {
        CreateClubRequestModel newClub = getBoockClub();

        createClubPage.openPage();
        createClubPage.fillOutTheFormAndSave(newClub);
        mainPage.clickMyClubsButton();

        ClubCardComponent myClubCard = mainPage.getClubByTitle(newClub.bookTitle());

        step("Проверяем, что в карточке клуба отобраается корректная информация", () -> {
            assertThat(myClubCard.getBookTitle())
                    .isEqualTo(newClub.bookTitle());

            assertThat(myClubCard.getPublicationYear())
                    .isEqualTo(newClub.publicationYear().toString());

            assertThat(myClubCard.getAuthors())
                    .isEqualTo(newClub.bookAuthors());

            assertThat(myClubCard.getDescription())
                    .isEqualTo(newClub.description());
        });
    }

    @Test
    @DisplayName("Ошибка, при попытке покинуть собственный клуб")
    void shouldNotAllowToLeaveOwnClub() {
        CreateClubRequestModel newClub = getBoockClub();

        createClubPage.openPage();
        createClubPage.fillOutTheFormAndSave(newClub);
        mainPage.clickMyClubsButton();

        ClubCardComponent myClubCard = mainPage.getClubByTitle(newClub.bookTitle());
        myClubCard.openClubPage();

        clubPage.waitForPageLoaded();

        step("Подтверждаем попытку покинуть клуб", () -> {
            clubPage.clickLeaveButton();
            confirm();
        });

        step("Проверяем системное сообщение об ошибке", () ->
                assertThat(clubPage.getErrorMessage())
                        .isEqualTo("Не удалось покинуть клуб")
        );
    }

    @Test
    @DisplayName("Успешное вступление в клуб")
    void shouldSuccessfullyJoinToClub() {
        ClubCardComponent club = mainPage.getFirstClub();
        club.joinToClub();

        mainPage.openMainPage();
        mainPage.clickMyJoiningClubsButton();

        ClubCardComponent clubCard = mainPage.getClubByTitle(club.getBookTitle());

        step("Проверяем, что клуб соответствует описанию", () -> {
            assertThat(club.getBookTitle())
                    .isEqualTo(clubCard.getBookTitle());

            assertThat(club.getPublicationYear())
                    .isEqualTo(clubCard.getPublicationYear());

            assertThat(club.getAuthors())
                    .isEqualTo(clubCard.getAuthors());

            assertThat(club.getDescription())
                    .isEqualTo(clubCard.getDescription());
        });
    }

    @Test
    @DisplayName("Успешное удаление клуба")
    void shouldSuccessfullyDeleteClub() {
        CreateClubRequestModel newClub = getBoockClub();
        ClubResponseModel response = clubHelper.createClub(user.tokens().access(), newClub);

        step("Удаляем клуб по id", () ->
                api.clubApiClient
                        .deleteClubById(user.tokens().access(), response.id())
        );

        mainPage.clickMyClubsButton();

        step("Проверяем системное сообщение об ошибке", () ->
                assertThat(mainPage.getResults())
                        .isEqualTo("Клубы не найдены")
        );
    }
}
