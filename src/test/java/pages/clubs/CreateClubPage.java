package pages.clubs;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import models.clubs.request.CreateClubRequestModel;
import pages.BasePage;
import static com.codeborne.selenide.Selenide.*;

public class CreateClubPage extends BasePage {

    private final SelenideElement bookTitle = $("#bookTitle");
    private final SelenideElement bookAuthors = $("#bookAuthors");
    private final SelenideElement publicationYear = $("#publicationYear");
    private final SelenideElement description = $("#description");
    private final SelenideElement telegramChatLink = $("#telegramChatLink");
    private final SelenideElement submitButton = $(".submit-btn");

    @Step("Открываем страницу cоздания клуба")
    public void openPage() {
        open("/clubs/create");
    }

    @Step("Заполняем форму и сохраняем клуб")
    public void fillOutTheFormAndSave(CreateClubRequestModel data) {
        bookTitle.setValue(data.bookTitle());
        bookAuthors.setValue(data.bookAuthors());
        publicationYear.setValue(data.publicationYear().toString());
        description.setValue(data.description());
        telegramChatLink.setValue(data.telegramChatLink());

        submitButton.click();
    }

}
