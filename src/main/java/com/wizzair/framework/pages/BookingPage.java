package com.wizzair.framework.pages;

import com.wizzair.framework.utils.ScrollHelper;
import com.wizzair.framework.utils.WaitStrategy;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static com.wizzair.framework.config.AppConfig.getPlatform;

/**
 * Page Object for Booking/Passenger Details page
 * Handles passenger information entry and price change modals
 */
public class BookingPage extends BasePage {
    FlightSearchPage flightSearchPage = new FlightSearchPage();

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/home_search_leavingStation")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement leavingFrom;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/airport_list_searchbar_click")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement searchBar;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/airport_list_item_code")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement searchResult;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/home_search_arrivalStation")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement goingTo;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/home_searchDates_departure")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement departureDate;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/home_search_searchButtonText")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement searchFlightsBtn;

    // 1. Flight Selection
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.wizzair.WizzAirApp:id/flight_select_journey_normal_price\").instance(0)")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement firstFlightPrice;

    // 2. Fare Selection
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Travel Light\"]")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement travelLightFare;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"show all benefits\")")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement showAllBenefits;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/fare_bundle_details_pager_item_select_btn")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement selectBasic;

    // 3, 4, 7, 9, 11, 13, 14. Standard Next/Bottom Button
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/bookingFlowBottomSheet_nextBtn")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement bookingNextButton;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/wdc_accept_conditions_checkbox")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement termsAndConditionCheckBox;

    // 5. WDC Discount Modal - Requires Scroll
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/wdc_no_or_back_button")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement wdcNoButton;

    // 6. PRM Selection
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/passengerAddNameFragment_prm_no_txt")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement prmNoSelection;

    // 8. Baggage Selection
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/baggageCheckedInView_smallCheckedInBaggage")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement smallCheckedInBaggage;

    // 10. Cabin Bag Selection
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/baggageListItemView_textView_cabin")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement cabinBagSelection;

    // 12. Seat Selection Skip
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/srf_no_seat_title")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement noSeatSelection;

    // 15, 16. Insurance
    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/insurance_no_insurance")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement noInsuranceOption;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/insurance_doneButtonSticky")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement insuranceDoneButton;

    // 17-21. Payment Form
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

    // 22-24. Finalize Payment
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

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"NEXT\")")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement bookingNextButton1;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/btn_select_date")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement okBtnOndatePicker;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/srf_seat_map_title")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement chooseYourSeatTitle;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/srf_seat_map_title")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement chooseYourSeatLaterTitle;


    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/insurance_travel")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement insuranceTravel;

    @AndroidFindBy(id = "changemode")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement priceChangeModal;

    @AndroidFindBy(id = "acceptpricechanged")
    @iOSXCUITFindBy(accessibility = "")
    private WebElement acceptPriceChangeButton;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Find booking\")")
    @iOSXCUITFindBy(accessibility = "Find booking") // iOS usually matches text to accessibility ID
    private WebElement findBookingTab;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"FIND MY BOOKING\")")
    @iOSXCUITFindBy(accessibility = "FIND MY BOOKING")
    private WebElement findMyBookingSection;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/last_name_edit_text")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='Last name']")
    private WebElement lastNameInput;

    @AndroidFindBy(id = "com.wizzair.WizzAirApp:id/login_button")
    @iOSXCUITFindBy(accessibility = "FIND MY BOOKING")
    private WebElement findMyBookingBtn;



    public void searchFlight(String leaving, String going, int dayToAdd){
        click(leavingFrom);
        ScrollHelper.scrollToText(leaving);
//        flightSearchPage.scrollToElement(leaving);
        click(goingTo);
        ScrollHelper.scrollToText(going);
        click(departureDate);
        selectFutureDate(dayToAdd);
        click(okBtnOndatePicker);
        click(searchFlightsBtn);
    }

    public void selectFirstFlightAndFare() {
        click(showAllBenefits);
        click(selectBasic);
        click(bookingNextButton1); // Continue
    }

    public void clickFirstFlight() {
        click(firstFlightPrice);
    }


    public void clickNextButton() {
        click(bookingNextButton);
    }

    public void clickTnCBox() {
        ScrollHelper.dragElementUpUntilVisible(termsAndConditionCheckBox);
        click(termsAndConditionCheckBox);
    }

    public void scrollAndClickWdcNo() {
        ScrollHelper.dragElementUpUntilVisible(wdcNoButton);
        click(wdcNoButton);
    }

    public void clickPrmNo() {
        click(prmNoSelection);
    }

    public void selectSmallBag() {
        click(smallCheckedInBaggage);
    }

    public void confirmCabinBag() {
        ScrollHelper.dragElementUpUntilVisible(cabinBagSelection);
        click(cabinBagSelection);
    }

    public void skipSeatSelection() {
        ScrollHelper.dragElementUpUntilVisible(noSeatSelection);
        click(noSeatSelection);
    }

    public void selectInsuranceOption(String option) {
        ScrollHelper.dragElementUpUntilVisible(noInsuranceOption);
        click(noInsuranceOption);
    }

    public void clickInsuranceDone() {
        click(insuranceDoneButton);
    }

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

    /**
     * Calculates a date by adding days to today and selects it on the calendar.
     * Supports both Android and iOS accessibility ID patterns.
     * @param daysToAdd Number of days to add from current date (e.g., 15)
     */
    public void selectFutureDate(int daysToAdd) {
        // 1. Calculate the target date
        LocalDate targetDate = LocalDate.now().plusDays(daysToAdd);

        // 2. Format for Android (matches your inspector: date-2026-03-31)
        String androidFormat = "date-" + targetDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        // 3. Format for iOS (usually just the day number or localized string)
        String iosFormat = String.valueOf(targetDate.getDayOfMonth());

        String platform = getPlatform().getValue(); // Your framework's platform getter

        try {
            WebElement dateElement;
            if (platform.equalsIgnoreCase("android")) {
                dateElement = driver.findElement(AppiumBy.accessibilityId(androidFormat));
            } else {
                // For iOS, if it's not just the day number, you might need a more complex string
                dateElement = driver.findElement(AppiumBy.accessibilityId(iosFormat));
            }

            click(dateElement);
        } catch (Exception e) {
            System.err.println("Target date element not found: " + targetDate.toString());
            // If not found, you might need to click 'Next Month' button here
            throw e;
        }
    }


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

    public void goToFindBooking() {
        click(findBookingTab);
        click(findMyBookingSection);
    }

    public void enterLastName(String lastName) {
        sendKeys(lastNameInput, lastName);
    }

    public String getEnteredLastName() {
        // Android uses 'text', iOS often uses 'value'
        String platform = getPlatform().getValue();
        return platform.equalsIgnoreCase("android") ?
                lastNameInput.getAttribute("text") :
                lastNameInput.getAttribute("value");
    }

    public void clickFindBooking() {
        click(findMyBookingBtn);

    }
}

