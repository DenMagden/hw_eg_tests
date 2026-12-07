package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import pages.components.HeaderComponent;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class MainPage {
    public final HeaderComponent header = new HeaderComponent();
    private final SelenideElement mainTitle = $("h1");

    @Step("Открыть главную страницу")
    public MainPage openPage() {
        open("/");
        mainTitle.shouldBe(visible);

        return this;
    }

    @Step("Проверить заголовок главной страницы: {expectedTitle}")
    public MainPage checkMainTitle(String expectedTitle) {
        mainTitle.shouldBe(visible).shouldHave(text(expectedTitle));

        return this;
    }
}
