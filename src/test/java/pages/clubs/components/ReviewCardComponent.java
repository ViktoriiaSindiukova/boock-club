package pages.clubs.components;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

public class ReviewCardComponent {

    private final SelenideElement readPages;
    private final SelenideElement reviewText;
    private final SelenideElement reviewerName;
    private final SelenideElement editReviewButton;
    private final SelenideElement deleteReviewButton;

    public ReviewCardComponent(SelenideElement review) {
        this.readPages = review.$(".read-pages");
        this.reviewText = review.$(".review-content p");
        this.reviewerName = review.$(".reviewer-name");
        this.editReviewButton = review.$(".edit-review-btn");
        this.deleteReviewButton = review.$(".delete-review-btn");
    }

    public String getReadPages() {
        return readPages.getText();
    }

    public String getReviewText() {
        return reviewText.getText();
    }

    public String getReviewerName() {
        return reviewerName.getText();
    }

    @Step("Нажимаем кнопку \"Редактировать\"")
    public void clickToEditReviewButton() {
        editReviewButton.click();
    }

    @Step("Нажимаем кнопку \"Удалить\"")
    public void clickToDeleteReviewButton() {
        deleteReviewButton.click();
    }
}
