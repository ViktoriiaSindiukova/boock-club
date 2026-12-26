package pages.clubs;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import pages.BasePage;
import pages.clubs.components.CreateReviewComponent;
import pages.clubs.components.ReviewCardComponent;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class ClubPage extends BasePage {

    private final CreateReviewComponent reviewComponent = new CreateReviewComponent();

    private final SelenideElement clubTitle = $(".club-content h1");
    private final SelenideElement leaveButton = $(".leave-btn");
    private final SelenideElement errorMessage = $(".club-details .error");
    private final SelenideElement addReviewButton = $(".add-review-btn");
    private final SelenideElement review = $(".review-card.user-review");

    @Step("Ожидаем загрузки страницы клуба")
    public void waitForPageLoaded() {
        clubTitle.shouldBe(visible);
    }

    @Step("Нажимаем кнопку \"Покинуть клуб\"")
    public void clickLeaveButton() {
        leaveButton.click();
    }

    @Step("Нажимаем кнопку \"Написать отзыв\"")
    public void clickAddReviewButton() {
        addReviewButton.click();
    }

    @Step("Проверяем сообщение об ошибке")
    public String getErrorMessage() {
        return errorMessage.shouldBe(visible).getText();
    }

    public CreateReviewComponent getReviewComponent() {
        return reviewComponent;
    }

    @Step("Выбираем карточку созданного отзыва")
    public ReviewCardComponent getReview() {
        return new ReviewCardComponent(
                review.shouldBe(visible)
        );
    }

    public void reviewIsDeleted() {
        review.shouldNotBe(visible);
    }
}
