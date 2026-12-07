package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import testdata.TestData;

import static com.codeborne.selenide.CollectionCondition.exactTexts;
import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.ScrollIntoViewOptions.Block.start;
import static com.codeborne.selenide.ScrollIntoViewOptions.instant;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;
import static config.Endpoints.URL_INTERNET;

public class InternetPage {

    private final SelenideElement
            tariffsBlock = $(".tariffs-list__wrapper"),
            targetBlock = $(".section.target-block"),
            checkAddressButton = targetBlock.$(".js-open-popup");

    private final ElementsCollection
            tariffCards = $$(".tariffs-list__wrapper .tariffs-list__item"),
            tariffNames = $$(".tariffs-list__item-title h2"),
            tariffsDescriptions = $$(".tariffs-list__item-title .tariffs-list__item-subtitle"),
            tariffPrices = $$(".tariffs-list__item-btn a");

    @Step("Открыть раздел «Интернет»")
    public InternetPage openPage() {
        open(URL_INTERNET);

        return this;
    }

    @Step("Прокрутить страницу до блока тарифов")
    public InternetPage scrollToTariffs() {
        tariffsBlock.scrollIntoView(instant().block(start));

        return this;
    }

    @Step("Проверить количество отображаемых тарифов")
    public InternetPage checkTariffsCount() {
        tariffCards.filterBy(visible)
                .shouldHave(size(TestData.INTERNET_TARIFF_COUNT));

        return this;
    }

    @Step("Проверить названия отображаемых тарифов")
    public InternetPage checkTariffsNames() {
        tariffNames.filterBy(visible)
                .shouldHave(exactTexts(
                        TestData.TARIFF_500_NAME, TestData.TARIFF_750_NAME, TestData.TARIFF_1250_NAME));

        return this;
    }

    @Step("Проверить ежемесячные цены тарифов")
    public InternetPage checkTariffsPrices() {
        tariffPrices.filterBy(visible)
                .shouldHave(exactTexts(
                        TestData.TARIFF_500_PRICE, TestData.TARIFF_750_PRICE, TestData.TARIFF_1250_PRICE));

        return this;
    }

    @Step("Проверить описания тарифов")
    public InternetPage checkTariffsDescriptions() {
        tariffsDescriptions.filterBy(visible)
                .shouldHave(exactTexts(
                        TestData.TARIFF_500_DESCRIPTION,
                        TestData.TARIFF_750_DESCRIPTION,
                        TestData.TARIFF_1250_DESCRIPTION));

        return this;
    }

    @Step("Перейти к оформлению тарифа «{tariffName}»")
    public InternetPage selectTariff(String tariffName) {
        tariffCards.findBy(text(tariffName))
                .$(".tariffs-list__item-btn a")
                .click();

        return this;
    }

    @Step("Прочитать цену в карточке тарифа «{tariffName}»")
    public String getTariffPrice(String tariffName) {

        return tariffCards.findBy(text(tariffName))
                .$(".tariffs-list__item-btn a").getText().replaceAll("\\D", "");
    }

    @Step("Прокрутить страницу до блока проверки адреса")
    public InternetPage scrollToTargetBlock() {
        targetBlock.scrollIntoView(instant().block(start));

        return this;
    }

    @Step("Открыть форму проверки адреса")
    public InternetPage openAddressCheckForm() {
        checkAddressButton.click();

        return this;
    }
}
