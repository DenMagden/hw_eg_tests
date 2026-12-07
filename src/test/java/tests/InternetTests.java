package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import pages.InternetPage;
import pages.OrderPage;
import pages.components.AddressCheckComponent;
import testdata.DataGenerator;
import testdata.TestData;

import java.util.stream.Stream;

@Epic("Электронный город")
@Feature("Домашний интернет")
public class InternetTests extends TestBase {

    private final DataGenerator dataGenerator = new DataGenerator();
    InternetPage internetPage = new InternetPage();
    public final AddressCheckComponent addressCheck = new AddressCheckComponent();
    OrderPage orderPage = new OrderPage();

    @Nested
    @DisplayName("Домашний интернет — позитивные сценарии")
    class Positive {

        @Test
        @DisplayName("Карточки тарифов показывают названия, цены и описания в заданном порядке")
        @Story("Тарифы домашнего интернета")
        @Severity(SeverityLevel.CRITICAL)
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
        @DisplayName("Переход к оформлению выбранного тарифа")
        @Story("Подключение интернета")
        @Severity(SeverityLevel.CRITICAL)
        @Description("Цена тарифа и итоговая сумма в форме заказа должны совпадать с ценой в каталоге.")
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

    @Nested
    @DisplayName("Домашний интернет — негативные сценарии")
    class Negative {

        @RepeatedTest(3)
        @DisplayName("Для несуществующего адреса появляется ошибка и отправка формы недоступна")
        @Story("Проверка адреса подключения")
        @Severity(SeverityLevel.NORMAL)
        void invalidConnectionAddressTest() {

            internetPage.openPage()
                    .scrollToTargetBlock()
                    .openAddressCheckForm();
            addressCheck
                    .checkFormVisible()
                    .checkAddressErrorHidden()
                    .setAddress(dataGenerator.generateAddress())
                    .checkAddressError()
                    .checkSubmitButtonDisabled();
        }
    }
}
