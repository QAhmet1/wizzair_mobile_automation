# Quick Start Guide

## Prerequisites Check

1. **Java**: `java -version` (should be 17+)
2. **Maven**: `mvn -version` (should be 3.6+)
3. **Appium**: `appium -v` (should be 2.0+)
4. **Android SDK**: `adb version` (for Android testing)
5. **Xcode**: `xcodebuild -version` (for iOS testing)

## Quick Setup (5 minutes)

### Step 1: Start Appium Server
```bash
appium
```

### Step 2: Connect Device/Emulator

**Android:**
```bash
adb devices
# If no device, start emulator:
emulator -avd <your-avd-name>
```

**iOS:**
```bash
xcrun simctl list devices
# Boot simulator:
xcrun simctl boot <device-udid>
```

### Step 3: Update Configuration

Edit `src/test/resources/config.properties`:
```properties
platform=Android
device.udid=<your-device-udid>
android.app.package=com.wizzair.WizzAirApp
```

### Step 4: Run Tests
```bash
mvn clean test
```

## Running Specific Scenarios

### Run by Tag
```bash
# Deep link scenario
mvn test -Dcucumber.filter.tags="@deep_link"

# Flight search scenario
mvn test -Dcucumber.filter.tags="@flight_search"

# Payment scenario
mvn test -Dcucumber.filter.tags="@payment"

# Background/resume scenario
mvn test -Dcucumber.filter.tags="@app_state"
```

### Run by Feature File
```bash
mvn test -Dcucumber.features="src/test/resources/features/01_deep_link_permissions.feature"
```

## Common Issues

### Issue: "Driver is null"
**Solution**: Check Appium server is running and device is connected

### Issue: "Failed to initialize Appium Driver"
**Solution**: 
- Verify UDID matches connected device
- Check app package/bundle ID is correct
- Ensure Appium server is accessible

### Issue: "Permission popup not handled"
**Solution**: Update `PermissionHandler.java` with actual button texts from your app

### Issue: "WebView context not found"
**Solution**: 
- Ensure WebView debugging is enabled
- Wait longer for WebView to load
- Check WebView context name pattern

## Configuration Override Examples

### Override Platform
```bash
mvn test -Dplatform=iOS
```

### Override Device
```bash
mvn test -Ddevice.udid=NEW_UDID
```

### Override Appium Port
```bash
mvn test -Dappium.server.port=4724
```

### Multiple Overrides
```bash
mvn test -Dplatform=Android -Ddevice.udid=emulator-5554 -Dappium.server.port=4723
```

## View Reports

### Cucumber HTML Report
Open: `target/cucumber-reports.html`

### Allure Report
```bash
mvn allure:serve
```

## Next Steps

1. Review `README.md` for detailed documentation
2. Update locator IDs in page objects with actual app IDs
3. Customize permission handler for your app's dialogs
4. Configure CI/CD pipeline for automated runs

