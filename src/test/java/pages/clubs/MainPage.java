package pages.clubs;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import pages.clubs.components.ClubCardComponent;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class MainPage {

    private final SelenideElement myClubsButton =  $$(".filter-option").findBy(text("Мои клубы"));
    private final SelenideElement myJoiningClubsButton =  $$(".filter-option").findBy(text("Участвую"));
    private final ElementsCollection clubCards = $$(".club-card");
    private final SelenideElement noResults = $(".no-results");

    @Step("Открываем страницу главныую страницу")
    public void openMainPage() {
        open("/");
    }

    @Step("Нажимаем на кнопку \"Мои клубы\"")
    public void clickMyClubsButton() {
        myClubsButton.click();
    }

    @Step("Нажимаем на кнопку \"Участвую\"")
    public void clickMyJoiningClubsButton() {
        myJoiningClubsButton.click();
    }

    @Step("Проверяем, что клуб с названием {bookTitle} отображается в списке")
    public ClubCardComponent getClubByTitle(String title) {
        return new ClubCardComponent(
                clubCards.findBy(text(title))
                        .shouldBe(visible)
        );
    }

    @Step("Проверяем, что клубов в списке нет")
    public String getResults() {
        return noResults.shouldBe(visible).text();
    }

    @Step("Выбираем первую карточку книжного клуба")
    public ClubCardComponent getFirstClub() {
        SelenideElement card = clubCards.first()
                .shouldBe(visible);

        return new ClubCardComponent(card);
    }
}
