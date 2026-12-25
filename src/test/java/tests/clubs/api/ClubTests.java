package tests.clubs.api;

import data.TestDataGenerator;
import models.clubs.response.ClubResponseModel;
import models.clubs.request.CreateClubRequestModel;
import models.clubs.response.ValidationErrorClubResponseModel;
import models.login.BadRequestResponseModel;
import models.user.TestUser;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tests.BaseTest;

import java.util.Map;

import static data.TestData.*;
import static data.TestDataGenerator.getTitle;
import static org.assertj.core.api.Assertions.assertThat;

import static io.qameta.allure.Allure.step;
import static specs.ClubSpec.*;
import static specs.UserSpec.noContentResponseSpec;

@DisplayName("Клубы пользователей")
public class ClubTests extends BaseTest {

    static TestUser user;

    @BeforeAll
    static void getUser() {
        user = helper.createAuthorizedUser();
    }

    @Test
    @DisplayName("Успешное создание клуба")
    void shouldSuccessfullyCreateClub() {
        CreateClubRequestModel newClub = getNewClub();
        ClubResponseModel response = clubHelper.createClub(user.tokens().access(), newClub);

        step("Порверка ответа", () -> {
            assertThat(response.id()).isGreaterThan(0);
            assertThat(response.bookAuthors()).isEqualTo(newClub.bookAuthors());
            assertThat(response.bookTitle()).isEqualTo(newClub.bookTitle());
            assertThat(response.publicationYear()).isEqualTo(newClub.publicationYear());
            assertThat(response.description()).isEqualTo(newClub.description());
            assertThat(response.owner()).isEqualTo(user.user().id());
        });
    }

    @Test
    @DisplayName("Ошибка создания клуба. Description не может быть null")
    void shouldReturnErrorWhenDescriptionIsNull() {
        CreateClubRequestModel newClub = new CreateClubRequestModel(
                TestDataGenerator.getUserName(),
                author,
                publicationYear,
                null,
                telegramUrl
        );

        ValidationErrorClubResponseModel response = step("Отправление post запроса со значением null в поле description", () ->
                api.clubApiClient
                        .createClub(user.tokens().access(), newClub)
                        .then()
                        .spec(validationErrorCreateClubResponseSpec)
                        .extract().as(ValidationErrorClubResponseModel.class)
        );

        step("Порверка ответа", () -> {
            assertThat(response.description().getFirst()).isEqualTo(requiredFieldNorBeNullText);
        });
    }

    @Test
    @DisplayName("Успешное получение информации о клубе по id")
    void shouldSuccessfullyGetClubById() {
        CreateClubRequestModel newClub = getNewClub();
        ClubResponseModel response = clubHelper.createClub(user.tokens().access(), newClub);

        ClubResponseModel clubInfo = step("Отправление get запроса с передачей id созданного клуба", () ->
                api.clubApiClient
                        .getClubById(user.tokens().access(), response.id())
                        .then()
                        .spec(successfulGetClubResponseSpec)
                        .extract()
                        .as(ClubResponseModel.class)
        );

        step("Порверка ответа", () -> {
            assertThat(newClub.bookAuthors()).isEqualTo(clubInfo.bookAuthors());
            assertThat(newClub.bookTitle()).isEqualTo(clubInfo.bookTitle());
            assertThat(newClub.publicationYear()).isEqualTo(clubInfo.publicationYear());
            assertThat(newClub.description()).isEqualTo(clubInfo.description());
            assertThat(clubInfo.owner()).isEqualTo(user.user().id());
            assertThat(clubInfo.id()).isEqualTo(response.id());
        });
    }

    @Test
    @DisplayName("Успешное изменение поля description у клуба")
    void shouldSuccessfullyUpdateClubById() {
        CreateClubRequestModel newClub = getNewClub();
        ClubResponseModel response = clubHelper.createClub(user.tokens().access(), newClub);

        ClubResponseModel clubInfo = step("Отправление patch запроса на изменение поля description", () ->
                api.clubApiClient
                        .updateClubById(
                                user.tokens().access(),
                                response.id(),
                                Map.of("description", "description"))
                        .then()
                        .spec(successfulGetClubResponseSpec)
                        .extract()
                        .as(ClubResponseModel.class)
        );

        step("Порверка, что значение поля изменилось", () -> {
            assertThat(response.id()).isEqualTo(clubInfo.id());
            assertThat(clubInfo.description()).isEqualTo("description");
            assertThat(clubInfo.bookTitle()).isEqualTo(response.bookTitle());
            assertThat(clubInfo.bookAuthors()).isEqualTo(response.bookAuthors());
            assertThat(clubInfo.publicationYear()).isEqualTo(response.publicationYear());
            assertThat(clubInfo.owner()).isEqualTo(user.user().id());
        });
    }

    @Test
    @DisplayName("Успешное удаление клуба по id")
    void shouldSuccessfullyDeleteClubById() {
        CreateClubRequestModel newClub = getNewClub();
        ClubResponseModel response = clubHelper.createClub(user.tokens().access(), newClub);

        step("Отправление запроса на удаление клуба по id и получение статуса 204", () ->
                api.clubApiClient
                        .deleteClubById(
                                user.tokens().access(),
                                response.id()
                        )
                        .then()
                        .spec(noContentResponseSpec)
        );
    }

    @Test
    @DisplayName("Ошибка удаления клуба, если пользователь не является его создателем")
    void shouldReturnForbiddenWhenDeletingAnotherUsersClub() {
        CreateClubRequestModel newClub = getNewClub();
        TestUser anotherUser = helper.createAuthorizedUser();

        ClubResponseModel club = step("Создаём клуб от имени нового пользователя", () ->
                clubHelper.createClub(anotherUser.tokens().access(), newClub)
        );

        BadRequestResponseModel errorResponse = step("Отправление запроса на удаление нового клуба другого пользователя", () ->
                api.clubApiClient
                        .deleteClubById(
                                user.tokens().access(),
                                club.id()
                        )
                        .then()
                        .spec(permissionDeniedResponseSpec)
                        .extract()
                        .as(BadRequestResponseModel.class)
        );

        step("Проверка текста ошибки", () ->
                assertThat(errorResponse.detail()).isEqualTo(permissionDeniedText)
        );
    }

    private CreateClubRequestModel getNewClub() {
        return new CreateClubRequestModel(
                getTitle(),
                author,
                publicationYear,
                description,
                telegramUrl
        );

    }

}
