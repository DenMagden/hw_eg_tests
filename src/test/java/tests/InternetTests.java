package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import pages.InternetPage;
import pages.OrderPage;
import testdata.TestData;

import java.util.stream.Stream;

@Epic("Электронный город")
@Feature("Домашний интернет")
public class InternetTests extends TestBase {

    InternetPage internetPage = new InternetPage();
    OrderPage orderPage = new OrderPage();

    @Test
    @Story("Тарифы домашнего интернета")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Карточки тарифов домашнего интернета")
    @Description("Проверяются количество и порядок видимых карточек, названия тарифов, ежемесячные цены и описания.")
    void internetTariffsTest() {
        internetPage.openPage()
                .scrollToTariffs()
                .checkTariffsCount()
                .checkTariffsNames()
                .checkTariffsPrices()
                .checkTariffsDescriptions();
    }

    static Stream<Arguments> internetTariffsData() {
        return Stream.of(
                Arguments.of(TestData.TARIFF_500_NAME, TestData.TARIFF_500_ORDER_PATH),
                Arguments.of(TestData.TARIFF_750_NAME, TestData.TARIFF_750_ORDER_PATH),
                Arguments.of(TestData.TARIFF_1250_NAME, TestData.TARIFF_1250_ORDER_PATH)
        );
    }

    @ParameterizedTest(name = "«{0}»")
    @MethodSource("internetTariffsData")
    @Story("Подключение интернета")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Оформление заказа на тариф")
    @Description("В форме заказа проверяются выбранный тариф и адрес страницы. Цена тарифа и итоговая сумма сверяются с ценой в каталоге.")
    void openTariffOrderPageTest(String tariffName, String expectedPath) {

        internetPage.openPage()
                .scrollToTariffs();

        String expectedPrice = internetPage.getTariffPrice(tariffName);

        internetPage.selectTariff(tariffName);

        orderPage.checkOrderUrl(expectedPath)
                .checkOrderPageTitle()
                .checkTariffName(tariffName)
                .checkTariffPrice(expectedPrice)
                .checkTotalPrice(expectedPrice)
                .checkOrderForm();
    }
}
