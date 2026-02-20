package com.wizzair.framework.pages;

import com.wizzair.framework.utils.ContextSwitcher;
import com.wizzair.framework.utils.WaitStrategy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/**
 * Page Object for Payment page
 * Handles WebView context switching for payment form
 */
public class PaymentPage extends BasePage {

    // Payment WebView container indicator
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/paymentWebView")
    @iOSXCUITFindBy(accessibility = "Payment WebView")
    private WebElement paymentWebView;

    // Card number input (in WebView)
    private static final String CARD_NUMBER_SELECTOR = "input[name='cardNumber'], input[id='cardNumber'], #cardNumber";

    // Cardholder name input (in WebView)
    private static final String CARDHOLDER_NAME_SELECTOR = "input[name='cardholderName'], input[id='cardholderName'], #cardholderName";

    // Expiry date input (in WebView)
    private static final String EXPIRY_DATE_SELECTOR = "input[name='expiryDate'], input[id='expiryDate'], #expiryDate";

    // CVV input (in WebView)
    private static final String CVV_SELECTOR = "input[name='cvv'], input[id='cvv'], #cvv";

    // Submit/Pay button (in WebView)
    private static final String SUBMIT_BUTTON_SELECTOR = "button[type='submit'], button.pay-button, #submitPayment";

    // Success message (back in native context)
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/paymentSuccess")
    @iOSXCUITFindBy(accessibility = "Payment Successful")
    private WebElement paymentSuccessMessage;

    /**
     * Check if payment page is loaded
     * @return true if payment WebView is visible
     */
    public boolean isPageLoaded() {
        try {
            return isDisplayed(paymentWebView);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Switch to WebView context for payment form
     * @return true if switch was successful
     */
    public boolean switchToWebViewContext() {
        // Wait for WebView to be available
        boolean webViewAvailable = ContextSwitcher.waitForWebViewContext(30);
        if (webViewAvailable) {
            return ContextSwitcher.switchToWebView();
        }
        return false;
    }

    /**
     * Switch back to native app context
     * @return true if switch was successful
     */
    public boolean switchToNativeContext() {
        return ContextSwitcher.switchToNative();
    }

    /**
     * Fill payment form in WebView
     * @param cardNumber Card number
     * @param cardholderName Cardholder name
     * @param expiryDate Expiry date (MM/YY)
     * @param cvv CVV code
     */
    public void fillPaymentForm(String cardNumber, String cardholderName, String expiryDate, String cvv) {
        // Switch to WebView context
        if (!switchToWebViewContext()) {
            throw new RuntimeException("Failed to switch to WebView context");
        }

        try {
            // Wait for form elements to be available
            WaitStrategy.waitForCondition(driver -> {
                try {
                    return driver.findElement(By.cssSelector(CARD_NUMBER_SELECTOR)).isDisplayed();
                } catch (Exception e) {
                    return false;
                }
            }, 30);

            // Fill card number
            WebElement cardNumberInput = driver.findElement(By.cssSelector(CARD_NUMBER_SELECTOR));
            cardNumberInput.clear();
            cardNumberInput.sendKeys(cardNumber);

            // Fill cardholder name
            WebElement cardholderNameInput = driver.findElement(By.cssSelector(CARDHOLDER_NAME_SELECTOR));
            cardholderNameInput.clear();
            cardholderNameInput.sendKeys(cardholderName);

            // Fill expiry date
            WebElement expiryDateInput = driver.findElement(By.cssSelector(EXPIRY_DATE_SELECTOR));
            expiryDateInput.clear();
            expiryDateInput.sendKeys(expiryDate);

            // Fill CVV
            WebElement cvvInput = driver.findElement(By.cssSelector(CVV_SELECTOR));
            cvvInput.clear();
            cvvInput.sendKeys(cvv);

            // Submit payment form
            WebElement submitButton = driver.findElement(By.cssSelector(SUBMIT_BUTTON_SELECTOR));
            submitButton.click();

            // Wait for payment processing and switch back to native
            try {
                Thread.sleep(3000); // Wait for payment processing
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            // Switch back to native context
            switchToNativeContext();

        } catch (Exception e) {
            // Try to switch back to native context even if there's an error
            switchToNativeContext();
            throw new RuntimeException("Failed to fill payment form: " + e.getMessage(), e);
        }
    }

    /**
     * Verify payment was successful
     * @return true if success message is displayed
     */
    public boolean verifyPaymentSuccess() {
        // Ensure we're in native context
        switchToNativeContext();
        try {
            return WaitStrategy.waitForElementVisible(paymentSuccessMessage, 30) != null;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Complete payment flow end-to-end
     * @param cardNumber Card number
     * @param cardholderName Cardholder name
     * @param expiryDate Expiry date
     * @param cvv CVV code
     * @return true if payment was successful
     */
    public boolean completePayment(String cardNumber, String cardholderName, String expiryDate, String cvv) {
        fillPaymentForm(cardNumber, cardholderName, expiryDate, cvv);
        return verifyPaymentSuccess();
    }
}

