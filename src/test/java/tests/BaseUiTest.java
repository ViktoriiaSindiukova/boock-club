package tests;


import com.codeborne.selenide.logevents.SelenideLogger;
import helpers.Attach;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

public class BaseUiTest extends BaseTest {

    @BeforeAll
    public static void setUp() {
        SelenideLogger.addListener(
                "Allure", new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(true)
        );
    }

    @AfterEach
    void tearDown() {
        Attach.screenshotAs("Allure");
        Attach.browserConsoleLogs();
    }
}
