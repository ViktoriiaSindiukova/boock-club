package pages.clubs.components;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;


public class ClubCardComponent {

    private final SelenideElement bookTitle;
    private final SelenideElement publicationYear;
    private final SelenideElement authors;
    private final SelenideElement description;
    private final SelenideElement openButton;
    private final SelenideElement joinButton;

    public ClubCardComponent(SelenideElement card) {
        this.bookTitle = card.$(".club-header h2");
        this.publicationYear = card.$(".year");
        this.authors = card.$(".authors");
        this.description = card.$(".description");
        this.openButton = card.$(".open-btn");
        this.joinButton = card.$(".join-btn");
    }

    public String getBookTitle() {
        return bookTitle.getText();
    }

    public String getPublicationYear() {
        return publicationYear.getText();
    }

    public String getAuthors() {
        return authors.getText();
    }

    public String getDescription() {
        return description.getText();
    }

    @Step("Открываем страницу книжного клуба")
    public void openClubPage() {
        openButton.click();
    }

    @Step("Вступаем в клуб")
    public void joinToClub() {
        joinButton.click();
    }
}
