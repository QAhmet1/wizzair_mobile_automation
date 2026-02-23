# Wizz Air Mobile Automation Framework

A comprehensive mobile test automation framework for Wizz Air mobile application, supporting both Android and iOS platforms with parallel execution capabilities.

## Framework Overview

This framework is designed following industry best practices for mobile test automation:

- **Cross-platform support**: Android and iOS
- **BDD approach**: Cucumber with Gherkin syntax
- **Page Object Model**: Maintainable and reusable page objects
- **No hardcoded values**: All configuration externalized
- **Proper synchronization**: Explicit waits, no hard sleeps
- **Clear locator strategy**: Platform-specific locators with fallbacks

## Framework Architecture

```
WizzAirAutomation/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/wizzair/
│   │           └── framework/
│   │               ├── config/          # Configuration management
│   │               ├── drivers/         # Driver factory and manager
│   │               ├── enums/           # Enumerations (Platform, etc.)
│   │               ├── pages/           # Page Object Model classes
│   │               └── utils/           # Utility classes (Wait, Scroll, Context, etc.)
│   └── test/
│       ├── java/
│       │   └── com/wizzair/
│       │       └── tests/
│       │           ├── hooks/           # Cucumber hooks (setup/teardown)
│       │           ├── runners/         # Test runners
│       │           └── steps/           # Step definitions
│       └── resources/
│           ├── config.properties        # Configuration file
│           └── features/                # Cucumber feature files
└── pom.xml                              # Maven dependencies
```

## Key Components

### 1. Configuration System (`config/`)
- **AppConfig**: Centralized configuration access
- **ConfigReader**: Properties file reader with system property override support
- All values configurable via `config.properties` or system properties

### 2. Driver Management (`drivers/`)
- **DriverFactory**: Creates platform-specific Appium drivers
- **DriverManager**: ThreadLocal-based driver management for parallel execution
- Supports both Android (UiAutomator2) and iOS (XCUITest)

### 3. Page Objects (`pages/`)
- **BasePage**: Common functionality for all pages
- **FlightDetailPage**: Flight details after deep link
- **FlightSearchPage**: Search results with infinite scroll
- **BookingPage**: Passenger details and price change handling
- **PaymentPage**: WebView payment form handling

### 4. Utilities (`utils/`)
- **WaitStrategy**: Explicit wait implementations (no hard sleeps)
- **ContextSwitcher**: Native ↔ WebView context switching
- **PermissionHandler**: System permission popup handling
- **ScrollHelper**: Scroll operations for infinite scroll scenarios
- **AppStateManager**: Background/foreground app state management

## Prerequisites

1. **Java**: JDK 17 or higher
2. **Maven**: 3.6+ 
3. **Appium**: 2.0+ installed globally or via npm
4. **Android**:
   - Android SDK
   - Android emulator or physical device
   - ADB configured
5. **iOS** (for iOS testing):
   - Xcode
   - iOS Simulator or physical device
   - ios-deploy (for physical devices)

## Setup Instructions

### 1. Clone the Repository
```bash
git clone https://github.com/QAhmet1/wizzair_mobile_automation.git
cd WizzAirAutomation
```

### 2. Install Appium
```bash
npm install -g appium
npm install -g appium-doctor
appium-doctor --android  # For Android
appium-doctor --ios      # For iOS
```

### 3. Configure Appium Server
Start Appium server:
```bash
appium
# Or with specific port:
appium -p 4723
```

### 4. Configure Device/Emulator

#### Android:
```bash
# List available devices
adb devices

# Start emulator (if using emulator)
emulator -avd <avd-name>
```

#### iOS:
```bash
# List available simulators
xcrun simctl list devices

# Boot simulator
xcrun simctl boot <device-udid>
```

### 5. Update Configuration

Edit `src/test/resources/config.properties`:

```properties
# Set your platform
platform=Android

# Set your device details
device.name=Pixel 7
device.udid=emulator-5554

# Set Appium server port
appium.server.port=4723

# Set app package/bundle ID
android.app.package=com.wizzair.WizzAirApp
ios.bundle.id=com.wizz.air
```

### 6. Install Dependencies
```bash
mvn clean install
```

## Running Tests

### Run All Tests
```bash
mvn test
```

### Run Specific Feature
```bash
mvn test -Dcucumber.filter.tags="@deep_link"
```

### Run Tests in Parallel
Parallel execution is configured in `pom.xml`. Adjust thread count:
```properties
parallel.thread.count=4
```

### Run with Specific Platform
```bash
mvn test -Dplatform=Android
# or
mvn test -Dplatform=iOS
```

### Run with System Properties Override
```bash
mvn test -Dappium.server.port=4724 -Ddevice.udid=NEW_UDID
```

## Test Scenarios

The framework includes 4 main test scenarios:

1. Deep Link Entry & Permissions (01_deep_link_permissions.feature)

Objective: Bypassing the home screen to directly access flight details.

Flow: Launch app via deep link → Handle system permission popups → Verify target flight details.

2. Flight Selection & Infinite Scroll (02_flight_search_infinite_scroll.feature)

Objective: Validating list performance and dynamic element loading.

Flow: Access flight list → Perform vertical scroll until target flight is visible → Select flight and proceed.

3. E2E Booking & Price Change Handling (03_payment_webview.feature)

Objective: Managing complex UI transitions and price fluctuations.

Flow: Fill passenger details → Handle "Price Changed" modal if it appears → Switch to WebView for secure payment entry. 

4. App State & Resilience (04_app_background_resume.feature)

Objective: Ensuring data integrity during multitasking.

Flow: Fill partial data → Move app to background (5s) → Resume app → Verify data is preserved.

## Design Decisions

### 1. Configuration-Driven Approach
- **Why**: No hardcoded values allows easy switching between environments, devices, and platforms
- **How**: All configuration in `config.properties` with system property override support

### 2. ThreadLocal Driver Management
- **Why**: Enables parallel test execution without driver conflicts
- **How**: Each thread maintains its own driver instance via `DriverManager`

### 3. Explicit Waits Over Hard Sleeps
- **Why**: More reliable and faster than fixed waits
- **How**: `WaitStrategy` utility with FluentWait and ExpectedConditions

### 4. Page Object Model
- **Why**: Maintainable, reusable, and follows industry standards
- **How**: Separate page classes with platform-specific locators using `@AndroidFindBy` and `@iOSXCUITFindBy`

### 5. Utility Classes
- **Why**: Reusable functionality across scenarios
- **How**: Separate utility classes for common operations (scroll, context switch, permissions, etc.)

### 6. Cucumber BDD
- **Why**: Business-readable test scenarios, better collaboration
- **How**: Feature files with step definitions mapping to page object methods

## Locator Strategy

The framework uses a multi-layered locator strategy:

1. **Primary**: Resource IDs (most stable)
2. **Secondary**: Accessibility IDs (iOS) / Content Description (Android)
3. **Tertiary**: XPath with text content (less stable, used sparingly)

Platform-specific locators are defined using:
- `@AndroidFindBy` for Android
- `@iOSXCUITFindBy` for iOS

## Synchronization Strategy

- **Explicit Waits**: Used throughout via `WaitStrategy` utility
- **FluentWait**: For custom conditions with polling
- **ExpectedConditions**: For common wait scenarios (visibility, clickability, etc.)
- **No Hard Sleeps**: All waits are conditional and timeout-based

## Parallel Execution

Parallel execution is supported via:
- **TestNG DataProvider**: `@DataProvider(parallel = true)`
- **ThreadLocal Drivers**: Each thread has isolated driver instance
- **Maven Surefire Plugin**: Configured for parallel method execution

Configuration:
```xml
<parallel>methods</parallel>
<threadCount>4</threadCount>
```

## Reporting

- **Cucumber HTML Report**: `target/cucumber-reports.html`
- **Allure Reports**: Integrated with Allure framework
- **Screenshots**: Automatically captured on test failures

Generate Allure report:
```bash
rm -rf allure-results && mvn clean test allure:report allure:serve
```

## Troubleshooting

### Driver Initialization Fails
- Verify Appium server is running: `appium`
- Check device connection: `adb devices` (Android) or `xcrun simctl list devices` (iOS)
- Verify UDID matches connected device
- Check app package/bundle ID is correct

### Permission Popups Not Handled
- Update `PermissionHandler` with actual button texts from your app
- Check if permission dialogs use custom UI elements

### WebView Context Switch Fails
- Ensure WebView is fully loaded before switching
- Check WebView debugging is enabled in app
- Verify context names match expected pattern

### Parallel Execution Issues
- Reduce thread count if tests are flaky
- Ensure each thread has unique device/UDID
- Check Appium server can handle concurrent sessions

## Limitations and Assumptions

1. **App Package/Bundle ID**: Assumes standard Wizz Air app identifiers. Update in config if different.
2. **Locator IDs**: Some locator IDs are placeholders. Update with actual IDs from app inspection.
3. **Permission Texts**: Permission handler uses common texts. May need adjustment for app-specific dialogs.
4. **WebView Selectors**: Payment form selectors are generic. Update with actual selectors from app.
5. **Device Availability**: Assumes at least one device/emulator is available for testing.

## Future Enhancements

- [ ] CI/CD integration (Jenkins, GitHub Actions)
- [ ] Cloud device integration (Sauce Labs, BrowserStack)
- [ ] Visual regression testing
- [ ] Performance testing integration
- [ ] Test data management system
- [ ] Enhanced reporting with video recording

``markdown
## 🚀 Next Development Stages
Based on the current stable Android implementation, the next focus areas are:
- **iOS Implementation**: Populating the empty `@iOSXCUITFindBy` locators once the .app/.ipa files are provided.
- **Parallel Optimization**: Fine-tuning `systemPort` and `udid` distribution for multi-device execution.
- **Advanced Failure Analysis**: Integrating automatic Page Source (XML) attachment to Allure reports.

## Contact

Ahmet Demir

https://www.linkedin.com/in/demirahmet6325/
