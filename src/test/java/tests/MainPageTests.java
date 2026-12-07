package tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.Nested;
import pages.MainPage;
import testdata.DataGenerator;
import testdata.TestData;

import java.net.URI;
import java.util.stream.Stream;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Configuration.baseUrl;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.url;
import static config.Endpoints.URL_EQUIPMENT;
import static config.Endpoints.URL_INTERNET;
import static config.Endpoints.URL_TV;
import static io.qameta.allure.Allure.step;
import static testdata.TestData.TEXT_MAIN_TITLE;

@Epic("Электронный город")
@Feature("Главная страница")
@Tag("main_page")
public class MainPageTests extends TestBase {

    private final DataGenerator dataGenerator = new DataGenerator();

    MainPage mainPage = new MainPage();

    @Nested
    @DisplayName("Главная страница — позитивные сценарии")
    class Positive {

        @Test
        @DisplayName("На главной странице отображаются заголовок и элементы шапки")
        @Story("Отображение главной страницы")
        @Severity(SeverityLevel.CRITICAL)
        void homePageShouldDisplayMainElementsTest() {

            mainPage.openPage().checkMainTitle(TEXT_MAIN_TITLE);
            mainPage.header
                    .checkLogo()
                    .checkPaymentButton()
                    .checkCabinetLink()
                    .checkNavigationMenu();
        }

        static Stream<Arguments> navigationMenuData() {

            return Stream.of(
                    Arguments.of(TestData.INTERNET_MENU_ITEM, URL_INTERNET, TestData.INTERNET_PAGE_TEXT),
                    Arguments.of(TestData.TV_MENU_ITEM, URL_TV, TestData.TV_PAGE_TEXT),
                    Arguments.of(TestData.EQUIPMENT_MENU_ITEM, URL_EQUIPMENT, TestData.EQUIPMENT_PAGE_TEXT)
            );
        }

        @ParameterizedTest(name = "«{0}»")
        @MethodSource("navigationMenuData")
        @DisplayName("Из главного меню открывается выбранный раздел")
        @Story("Навигация по сайту")
        @Severity(SeverityLevel.CRITICAL)
        void navigationMenuTest(String menuItem, String expectedPath, String expectedText) {

            mainPage.openPage().header.clickMenuItem(menuItem);
            step("Проверить адрес раздела " + expectedPath, () ->
                    webdriver().shouldHave(url(URI.create(baseUrl).resolve(expectedPath).toString())));
            step("Проверить содержимое раздела: " + expectedText, () ->
                    $("body").shouldHave(text(expectedText)));
        }
    }

    @Nested
    @DisplayName("Главная страница — негативные сценарии")
    class Negative {

        @RepeatedTest(3)
        @DisplayName("Неподдерживаемый город отсутствует в результатах поиска")
        @Story("Выбор города")
        @Severity(SeverityLevel.NORMAL)
        void searchNonExistingCityTest() {

            mainPage.openPage().header
                    .openCitySelector()
                    .checkCityNotAvailable(dataGenerator.generateCity());
        }
    }
}
