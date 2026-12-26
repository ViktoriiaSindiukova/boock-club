package pages;

import models.LocalStorageAuthRequestBody;
import models.registration.response.UserInfoResponseModel;
import tools.jackson.databind.ObjectMapper;

import static io.qameta.allure.Allure.step;
import static com.codeborne.selenide.Selenide.localStorage;
import static com.codeborne.selenide.Selenide.open;

public class BasePage {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static void setSession(UserInfoResponseModel user, String accessToken, String refreshToken) {
        step("Передаём данные пользоватея браузеру", () -> {
            String session = objectMapper.writeValueAsString(new LocalStorageAuthRequestBody(
                   user,
                    accessToken,
                    refreshToken,
                    true
            ));

            open("/favicon.ico");
            localStorage().setItem("book_club_auth", session);
            open("/");
        });
    }

}
