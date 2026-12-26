package pages.clubs.components;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import models.clubs.request.CreateClubReviewRequestModel;
import org.openqa.selenium.Keys;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class CreateReviewComponent {

    private final SelenideElement assessment = $("#assessment");
    private final SelenideElement readPages = $("#readPages");
    private final SelenideElement review = $("#review");
    private final SelenideElement saveButton = $(".save-btn");
    private final SelenideElement error = $(".error");

    @Step("Заполняем форму и сохраняем отзыв")
    public void fillOutTheFormAndSave(CreateClubReviewRequestModel data) {
        assessment.setValue(data.assessment().toString());
        readPages.setValue(data.readPages().toString());
        review.setValue(data.review());

        saveButton.click();
    }

    @Step("Оставляем пустым поле \"Оценка\" и сохраняем отзыв")
    public void setEmptyValueInAssessmentAndSave() {
        assessment.shouldBe(visible).click();
        assessment.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        assessment.sendKeys(Keys.BACK_SPACE);

        saveButton.click();
    }

    @Step("Получаем текст ошибки")
    public String getError() {
        return error.shouldBe(visible)
                .getText();
    }
}
