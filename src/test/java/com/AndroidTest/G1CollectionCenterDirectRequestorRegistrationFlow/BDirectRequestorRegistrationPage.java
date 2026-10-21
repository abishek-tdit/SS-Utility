package com.AndroidTest.G1CollectionCenterDirectRequestorRegistrationFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import utilities.AEnglishDirectRequestorData;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BDirectRequestorRegistrationPage extends BaseClassMobile {

    public void clickDirectRequestorRegistration() throws InterruptedException {

        try {
            // Scroll down to Direct Requestor Registration
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))" +
                                    ".scrollIntoView(new UiSelector().description(\"Direct Requestor Registration\"))"));

            // Click Direct Requestor Registration
            WebElement directRequestorRegistration = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Direct Requestor Registration")));

            directRequestorRegistration.click();

            ExtentTestListener.logStep("Direct Requestor Registration clicked");


            // Click District Dropdown
            WebElement districtDropdown = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Select District *")));
            districtDropdown.click();

            ExtentTestListener.logStep("District dropdown clicked");

            // Select District - Ishbiliyah
            WebElement district = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Ishbiliyah")));
            district.click();

            ExtentTestListener.logStep("District selected: Ishbiliyah");


            // First Name
            WebElement firstName = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.EditText\").instance(0)")));
            firstName.click();
            firstName.sendKeys("Ramesh");

            ExtentTestListener.logStep("First Name entered: Ramesh");

            // Last Name
            WebElement lastName = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.EditText\").instance(2)")));
            lastName.click();
            lastName.sendKeys("kumar");

            ExtentTestListener.logStep("Last Name entered: kumar");

            // Hide keyboard
            try {
                driver.hideKeyboard();
            } catch (Exception e) {
                ExtentTestListener.logStep("Keyboard not visible");
            }

            Thread.sleep(1000);

            // Scroll down a little
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"));

            Thread.sleep(2000);

            // Click Gender Dropdown only if visible
            try {
                WebElement genderDropdown = new WebDriverWait(driver, Duration.ofSeconds(3))
                        .until(ExpectedConditions.elementToBeClickable(
                                AppiumBy.accessibilityId("Gender *")));

                genderDropdown.click();
                ExtentTestListener.logStep("Gender dropdown clicked");

                // Select Male only if dropdown is available
                try {
                    WebElement male = new WebDriverWait(driver, Duration.ofSeconds(3))
                            .until(ExpectedConditions.elementToBeClickable(
                                    AppiumBy.accessibilityId("Male")));

                    male.click();
                    ExtentTestListener.logStep("Male selected");

                } catch (TimeoutException e) {
                    ExtentTestListener.logStep("Male option not visible - skipped");
                }

            } catch (TimeoutException e) {
                ExtentTestListener.logStep("Gender dropdown not visible - skipped");
            }


            // MOBILE NUMBER - AUTO GENERATE UNIQUE NUMBER FROM DB
            EMobileNumber1 mobileNumberGenerator = new EMobileNumber1();

            // Generate unique mobile number based on city
            String mobileNumberValue =
                    mobileNumberGenerator.getUniqueMobileNumber("Bqaiq");

            System.out.println("==========================================");
            System.out.println("Generated Mobile Number : " + mobileNumberValue);
            System.out.println("==========================================");

            ExtentTestListener.logStep(
                    "Generated Mobile Number : " + mobileNumberValue
            );

            // Save generated mobile number for later verification
            AEnglishDirectRequestorData.setGeneratedMobileNumber(mobileNumberValue);

            // Enter Mobile Number
            WebElement mobileNumber = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath(
                                    "//android.widget.ScrollView/android.widget.EditText[3]"
                            )
                    )
            );

            mobileNumber.click();
            mobileNumber.clear();
            mobileNumber.sendKeys(mobileNumberValue);

            ExtentTestListener.logStep("Mobile Number entered");


// ============================================================
// PASSWORD
// ============================================================

            WebElement password = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath(
                                    "//android.widget.ScrollView/android.widget.EditText[4]"
                            )
                    )
            );

            password.click();
            password.clear();
            password.sendKeys("Admin@194");

            ExtentTestListener.logStep("Password entered");


// ============================================================
// CONFIRM PASSWORD
// ============================================================

            WebElement confirmPassword = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath(
                                    "//android.widget.ScrollView/android.widget.EditText[5]"
                            )
                    )
            );

            confirmPassword.click();
            confirmPassword.clear();
            confirmPassword.sendKeys("Admin@194");

            ExtentTestListener.logStep("Confirm Password entered");


// ============================================================
// IBAN
// ============================================================

            WebElement iban = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath(
                                    "//android.widget.ScrollView/android.widget.EditText[6]"
                            )
                    )
            );

            iban.click();
            iban.clear();
            iban.sendKeys("SA0380000000608010167519");

            ExtentTestListener.logStep("IBAN entered");


// ============================================================
// BIC
// ============================================================

            WebElement bic = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath(
                                    "//android.widget.ScrollView/android.widget.EditText[7]"
                            )
                    )
            );

            bic.click();
            bic.clear();
            bic.sendKeys("SMARTSRT");

            ExtentTestListener.logStep("BIC entered");


// ============================================================
// HIDE KEYBOARD
// ============================================================

            try {
                driver.hideKeyboard();
            } catch (Exception e) {
                ExtentTestListener.logStep("Keyboard not visible");
            }


// ============================================================
// BENEFICIARY NAME
// ============================================================

            WebElement beneficiaryName = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath(
                                    "//android.widget.ScrollView/android.widget.EditText[8]"
                            )
                    )
            );

            beneficiaryName.click();
            beneficiaryName.clear();
            beneficiaryName.sendKeys("Ramesh Kumar");

            ExtentTestListener.logStep("Beneficiary Name entered");


// ============================================================
// HIDE KEYBOARD
// ============================================================

            try {
                driver.hideKeyboard();
            } catch (Exception e) {
                ExtentTestListener.logStep("Keyboard not visible");
            }


// ============================================================
// SEND OTP
// ============================================================

            WebElement sendOTP = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Send OTP")
                    )
            );

            sendOTP.click();

            ExtentTestListener.logStep("Send OTP clicked");

            System.out.println("Waiting for OTP from database...");


// ============================================================
// GET OTP FROM DATABASE
// ============================================================

// Small polling loop instead of fixed 30-second Thread.sleep
            String otp = null;

            int maxAttempts = 30;

            for (int attempt = 1; attempt <= maxAttempts; attempt++) {

                otp = mobileNumberGenerator.getOTP(mobileNumberValue);

                if (otp != null && !otp.trim().isEmpty()) {

                    System.out.println("==========================================");
                    System.out.println("Mobile Number : " + mobileNumberValue);
                    System.out.println("OTP           : " + otp);
                    System.out.println("==========================================");

                    ExtentTestListener.logStep(
                            "OTP retrieved from DB : " + otp
                    );

                    break;
                }

                System.out.println(
                        "OTP not available yet. Attempt "
                                + attempt
                                + "/"
                                + maxAttempts
                );

                Thread.sleep(1000);
            }


            // OTP VALIDATION
            if (otp == null || otp.trim().isEmpty()) {

                ExtentTestListener.logStep(
                        "OTP was not retrieved from database"
                );

                throw new RuntimeException(
                        "OTP not found in database for mobile number : "
                                + mobileNumberValue
                );
            }




//            // ENTER OTP
//            // Replace this XPath with your actual OTP field XPath
//            WebElement otpField = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            AppiumBy.xpath(
//                                    "//android.widget.ScrollView/android.widget.EditText[9]"
//                            )
//                    )
//            );
//
//            otpField.click();
//            otpField.clear();
//            otpField.sendKeys(otp);


            ExtentTestListener.logStep("Entered OTP Manually");
            ExtentTestListener.logStep("OTP Printed In Console");

            System.out.println("OTP entered successfully : " + otp);
            Thread.sleep(6000);

            // Submit
            try {
                WebElement submitButton = new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(ExpectedConditions.elementToBeClickable(
                                AppiumBy.accessibilityId("Submit")));

                submitButton.click();

                ExtentTestListener.logStep("Submit button clicked");

            } catch (TimeoutException e) {

                ExtentTestListener.logStep("Submit button not visible/clickable - skipped");
            }


            //OK-POPUP
            WebElement okButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("OK")));

            okButton.click();

            ExtentTestListener.logStep("OK popup clicked");
        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("Failed to enter registration details: " + e.getMessage());
            e.printStackTrace();

            throw e;
        }
    }
}