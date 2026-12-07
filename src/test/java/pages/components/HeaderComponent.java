package pages.components;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import testdata.TestData;

import static com.codeborne.selenide.CollectionCondition.exactTexts;
import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class HeaderComponent {

    private final SelenideElement
            logoHeader = $(".header-logo img"),
            paymentButton = $(".header-button a"),
            cabinetLink = $(".header-cabinet a"),
            citySelector = $(".header-city");

    private final ElementsCollection
            navigationMenuItems = $$(".header-bottom .header-menu__name"),
            cities = $$(".header-city .custom__dropdown-list li");

    @Step("Проверить отображение логотипа")
    public HeaderComponent checkLogo() {
        logoHeader.shouldBe(visible);

        return this;
    }

    @Step("Проверить отображение кнопки Оплатить")
    public HeaderComponent checkPaymentButton() {
        paymentButton.shouldBe(visible)
                .shouldHave(exactText(TestData.PAYMENT_BUTTON_TEXT));

        return this;
    }

    @Step("Проверить отображение ссылки на Личный кабинет")
    public HeaderComponent checkCabinetLink() {
        cabinetLink.shouldBe(visible)
                .shouldHave(exactText(TestData.CABINET_LINK_TEXT));

        return this;
    }

    @Step("Проверить названия и порядок пунктов главного меню")
    public HeaderComponent checkNavigationMenu() {
        navigationMenuItems.shouldHave(exactTexts(
                TestData.INTERNET_MENU_ITEM, TestData.TV_MENU_ITEM, TestData.HOME_MENU_ITEM,
                TestData.EQUIPMENT_MENU_ITEM, TestData.HELP_MENU_ITEM
        ));

        return this;
    }

    @Step("Выбрать в главном меню раздел «{menuItem}»")
    public HeaderComponent clickMenuItem(String menuItem) {
        navigationMenuItems.findBy(exactText(menuItem))
                .click();

        return this;
    }

    @Step("Открыть список городов»")
    public HeaderComponent openCitySelector() {
        citySelector.shouldBe(visible).click();

        return this;
    }

    @Step("Проверить отсутствие города «{city}» в списке")
    public HeaderComponent checkCityNotAvailable(String city) {

        cities.filterBy(visible).shouldHave(sizeGreaterThan(0));
        cities.filterBy(exactText(city)).shouldHave(size(0));

        return this;
    }
}
