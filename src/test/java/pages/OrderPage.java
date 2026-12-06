package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import testdata.TestData;

import java.net.URI;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Configuration.baseUrl;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.url;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderPage {

    private final SelenideElement
            orderTitle = $(".order__title"),
            orderForm = $(".order__left"),
            tariffName = $(".order__bill-item:not(.js-connection-price) .order__bill-desc"),
            tariffPrice = $(".order__bill-value.price-m"),
            totalPrice = $(".order__total-value");


    @Step("Проверить путь страницы заказа: {expectedPath}")
    public OrderPage checkOrderUrl(String expectedPath) {
        webdriver().shouldHave(url(URI.create(baseUrl).resolve(expectedPath).toString()));

        return this;
    }

    @Step("Проверить заголовок страницы заказа")
    public OrderPage checkOrderPageTitle() {
        orderTitle.shouldHave(text(TestData.ORDER_PAGE_TITLE));

        return this;
    }

    @Step("Проверить, что в заказе выбран тариф «{tariff}»")
    public OrderPage checkTariffName(String tariff) {
        tariffName.shouldHave(text(tariff));

        return this;
    }

    @Step("Сверить цену тарифа с карточкой: {expectedPrice} руб.")
    public OrderPage checkTariffPrice(String expectedPrice) {

        String actualPrice = tariffPrice.shouldBe(visible)
                .getText()
                .replaceAll("\\D", "");

        assertEquals(expectedPrice, actualPrice);

        return this;
    }

    @Step("Проверить итоговую сумму заказа: {expectedPrice} руб.")
    public OrderPage checkTotalPrice(String expectedPrice) {

        String actualPrice = totalPrice.shouldBe(visible)
                .getText()
                .replaceAll("\\D", "");

        assertEquals(expectedPrice, actualPrice);

        return this;
    }

    @Step("Проверить видимость формы заказа и поля ввода")
    public OrderPage checkOrderForm() {
        orderForm.shouldBe(visible);
        orderForm.$("input").shouldBe(visible);

        return this;
    }
}
