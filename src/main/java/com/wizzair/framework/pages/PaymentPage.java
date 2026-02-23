package com.wizzair.framework.pages;

import com.wizzair.framework.utils.ScrollHelper;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * Page Object for Payment page
 * Handles WebView context switching for payment form
 */
public class PaymentPage extends BasePage {


    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/paymentFragment_paymentOptions_creditCard")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement creditCardOption;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/creditCard_cardNumber_textInputEditText")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement cardNumberInput;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/creditCard_cardHolderName_textInputEditText")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement cardHolderInput;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/creditCard_expiry_textInputEditText")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement cardExpiryInput;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/creditCard_cvc_textInputEditText")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement cardCvcInput;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/creditCard_done")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement cardDoneButton;


    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/paymentFragment_ppgccOutgoing_checkBox")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement termsCheckbox;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/paymentFragment_payButton")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement payButton;

    // 25-26. Errors
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Payment failed\")")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement paymentFailedHeader;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/paymentError_description")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement errorDescription;


    public void selectCreditCard() {
        click(creditCardOption);
    }

    public void enterPaymentDetails(String cardNo, String holder, String expiry, String cvc) {
        sendKeys(cardNumberInput, cardNo);
        sendKeys(cardHolderInput, holder);
        sendKeys(cardExpiryInput, expiry);
        sendKeys(cardCvcInput, cvc);
    }

    public void clickCardDone() {
        click(cardDoneButton);
    }

    public void tickTermsCheckbox() {
        ScrollHelper.dragElementUpUntilVisible(termsCheckbox);
        click(termsCheckbox);
    }

    public void clickPayButton() {
        click(payButton);
    }

    public void verifyPaymentFailedText(String expectedText) {
        isDisplayed(paymentFailedHeader);
    }

    public void verifyErrorDescriptionIsVisible() {
        isDisplayed(errorDescription);
    }

}

