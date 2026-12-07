package pages.components;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import testdata.TestData;

import static com.codeborne.selenide.Condition.disabled;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class AddressCheckComponent {

    private final SelenideElement
            addressForm = $("#proverka-interneta"),
            addressInput = addressForm.$("input[name='connectAddress']"),
            addressNotExist = addressForm.$(".not-exist"),
            checkButton = addressForm.$(".js-address-check");


    @Step("Проверить отображение формы проверки адреса")
    public AddressCheckComponent checkFormVisible() {
        addressForm.shouldBe(visible);
        addressInput.shouldBe(visible);

        return this;
    }

    @Step("Ввести адрес: {address}")
    public AddressCheckComponent setAddress(String address) {
        addressInput.setValue(address);

        return this;
    }

    @Step("Проверить отсутствие ошибки до ввода адреса")
    public AddressCheckComponent checkAddressErrorHidden() {
        addressNotExist.shouldBe(hidden);

        return this;
    }

    @Step("Проверить ошибку поиска адреса")
    public AddressCheckComponent checkAddressError() {
        addressNotExist.shouldBe(visible)
                .shouldHave(exactText(TestData.ERROR_INCORRECT_ADDRESS));

        return this;
    }
    @Step("Проверить, что кнопка не активна")
    public AddressCheckComponent checkSubmitButtonDisabled() {
        checkButton.shouldBe(disabled);

        return this;
    }
}
