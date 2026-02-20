package com.wizzair.framework.pages;

import com.wizzair.framework.utils.WaitStrategy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * Page Object for Booking/Passenger Details page
 * Handles passenger information entry and price change modals
 */
public class BookingPage extends BasePage {

    // Price change modal
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/priceChangeModal")
    @iOSXCUITFindBy(accessibility = "Price Changed")
    private WebElement priceChangeModal;

    // Accept/Continue button on price change modal
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/acceptPriceChange")
    @iOSXCUITFindBy(accessibility = "Accept")
    private WebElement acceptPriceChangeButton;

    // Passenger details form
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/passengerForm")
    @iOSXCUITFindBy(accessibility = "Passenger Form")
    private WebElement passengerForm;

    // First name input
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/firstName")
    @iOSXCUITFindBy(accessibility = "First Name")
    private WebElement firstNameInput;

    // Last name input
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/lastName")
    @iOSXCUITFindBy(accessibility = "Last Name")
    private WebElement lastNameInput;

    // Email input
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/email")
    @iOSXCUITFindBy(accessibility = "Email")
    private WebElement emailInput;

    // Phone number input
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/phone")
    @iOSXCUITFindBy(accessibility = "Phone")
    private WebElement phoneInput;

    // Continue to payment button
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/continueToPayment")
    @iOSXCUITFindBy(accessibility = "Continue to Payment")
    private WebElement continueToPaymentButton;

    /**
     * Check if price change modal is displayed
     * @return true if modal is visible
     */
    public boolean isPriceChangeModalDisplayed() {
        try {
            return isDisplayed(priceChangeModal);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Handle price change modal by accepting the new price
     */
    public void handlePriceChangeModal() {
        if (isPriceChangeModalDisplayed()) {
            click(acceptPriceChangeButton);
            // Wait for modal to disappear
            WaitStrategy.waitForElementInvisible(priceChangeModal, 10);
        }
    }

    /**
     * Enter first name
     * @param firstName First name
     */
    public void enterFirstName(String firstName) {
        click(firstNameInput);
        sendKeys(firstNameInput, firstName);
    }

    /**
     * Enter last name
     * @param lastName Last name
     */
    public void enterLastName(String lastName) {
        click(lastNameInput);
        sendKeys(lastNameInput, lastName);
    }

    /**
     * Enter email address
     * @param email Email address
     */
    public void enterEmail(String email) {
        click(emailInput);
        sendKeys(emailInput, email);
    }

    /**
     * Enter phone number
     * @param phone Phone number
     */
    public void enterPhone(String phone) {
        click(phoneInput);
        sendKeys(phoneInput, phone);
    }

    /**
     * Fill passenger details form
     * @param firstName First name
     * @param lastName Last name
     * @param email Email address
     * @param phone Phone number
     */
    public void fillPassengerDetails(String firstName, String lastName, String email, String phone) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterEmail(email);
        enterPhone(phone);
    }

    /**
     * Get entered first name value
     * @return First name text
     */
    public String getFirstName() {
        try {
            return firstNameInput.getAttribute("text");
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Get entered last name value
     * @return Last name text
     */
    public String getLastName() {
        try {
            return lastNameInput.getAttribute("text");
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Get entered email value
     * @return Email text
     */
    public String getEmail() {
        try {
            return emailInput.getAttribute("text");
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Verify that passenger details are preserved after app resume
     * @param expectedFirstName Expected first name
     * @param expectedLastName Expected last name
     * @param expectedEmail Expected email
     * @return true if all values match
     */
    public boolean verifyPassengerDetailsPreserved(String expectedFirstName, String expectedLastName, String expectedEmail) {
        String actualFirstName = getFirstName();
        String actualLastName = getLastName();
        String actualEmail = getEmail();

        return actualFirstName.equals(expectedFirstName) &&
               actualLastName.equals(expectedLastName) &&
               actualEmail.equals(expectedEmail);
    }

    /**
     * Click continue to payment button
     */
    public void continueToPayment() {
        click(continueToPaymentButton);
    }

    /**
     * Check if booking page is loaded
     * @return true if passenger form is visible
     */
    public boolean isPageLoaded() {
        try {
            return isDisplayed(passengerForm);
        } catch (Exception e) {
            return false;
        }
    }
}

