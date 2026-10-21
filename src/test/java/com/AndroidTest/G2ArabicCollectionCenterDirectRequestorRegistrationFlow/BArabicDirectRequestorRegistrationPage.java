package com.AndroidTest.G2ArabicCollectionCenterDirectRequestorRegistrationFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import utilities.BArabicDirectRequestorData;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BArabicDirectRequestorRegistrationPage extends BaseClassMobile {

    public void clickDirectRequestorRegistration() {

        try {

            // Scroll until the Arabic option is visible
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector().description(\"تسجيل مقدم الطلب المباشر\"))"));


            // Click Direct Requestor Registration
            WebElement directRequestor = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("تسجيل مقدم الطلب المباشر")));
            directRequestor.click();
            ExtentTestListener.logStep("Direct Requestor Registration clicked");


            // Click District dropdown
            WebElement districtDropdown = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("الحي *")));
            districtDropdown.click();
            ExtentTestListener.logStep("District dropdown clicked");


            //=========================================================
            // Select District - إشبيلية
            //=========================================================
            ExtentTestListener.logStep("Selecting District: إشبيلية");

            WebElement districtOption = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("إشبيلية")));

            districtOption.click();

            ExtentTestListener.logStep("District selected successfully: إشبيلية");

            Thread.sleep(2000);


            // First Name
            WebElement firstName = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[1]")));

            firstName.click();
            firstName.clear();
            firstName.sendKeys("شانكار");

            ExtentTestListener.logStep("First Name Actual Value : " + firstName.getText());


            // Last Name
            WebElement lastName = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[3]")));

            lastName.click();
            lastName.clear();
            lastName.sendKeys("كومار");

            ExtentTestListener.logStep("Last Name Actual Value : " + lastName.getText());

            hideKeyboardIfVisible();


            // Gender Dropdown
            WebElement genderDropdown = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.Button[contains(@content-desc,'الجنس')]")));

            genderDropdown.click();

            ExtentTestListener.logStep("Gender dropdown clicked");

            // Male Option
            WebElement maleOption = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("ذكر")));

            maleOption.click();

            ExtentTestListener.logStep("Male selected");

            // MOBILE NUMBER - AUTO GENERATE UNIQUE NUMBER FROM DB
            EMobileNumber2 mobileNumberGenerator = new EMobileNumber2();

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
            BArabicDirectRequestorData.setGeneratedMobileNumber(mobileNumberValue);

            // Scroll down to Mobile Number field
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"));

            Thread.sleep(1000);

            // Mobile Number
            WebElement mobileNumber = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[3]")));

            mobileNumber.click();
            mobileNumber.clear();
            mobileNumber.sendKeys(mobileNumberValue);

            ExtentTestListener.logStep("Mobile Number entered");

            // Password
            WebElement password = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[4]")));

            password.click();
            password.clear();
            password.sendKeys("Admin@194");

            ExtentTestListener.logStep("Password entered");


            // Confirm Password
            WebElement confirmPassword = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[5]")));

            confirmPassword.click();
            confirmPassword.clear();
            confirmPassword.sendKeys("Admin@194");

            ExtentTestListener.logStep("Confirm Password entered");

            hideKeyboardIfVisible();

            // Scroll down to IBAN section
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"));

            Thread.sleep(1000);


             // IBAN
            WebElement iban = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[6]")));

            iban.click();
            iban.clear();
            iban.sendKeys("SA0380000000608010167519");

            ExtentTestListener.logStep("IBAN entered");

            hideKeyboardIfVisible();

            // BIC
            WebElement bic = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[7]")));

            bic.click();
            bic.clear();
            bic.sendKeys("SMARTSRT");

            ExtentTestListener.logStep("BIC entered");

            hideKeyboardIfVisible();

            // Beneficiary Name (Arabic)
            WebElement beneficiaryName = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[8]")));

            beneficiaryName.click();
            beneficiaryName.clear();
            beneficiaryName.sendKeys("راميش كومار");

            ExtentTestListener.logStep("Beneficiary Name entered");

            hideKeyboardIfVisible();

            // Send OTP
            WebElement sendOTP = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("أرسل رمز المرور")));

            sendOTP.click();
            ExtentTestListener.logStep("Send OTP clicked");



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

            ExtentTestListener.logStep("Entered OTP Manually");
            ExtentTestListener.logStep("OTP Printed In Console");

            System.out.println("OTP entered successfully : " + otp);
            Thread.sleep(6000);

            // Send
            WebElement sendButton = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.Button[@content-desc='إرسال']")));

            sendButton.click();
            ExtentTestListener.logStep("Send clicked");

            // Confirm
            WebElement confirmButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("تأكيد")));

            confirmButton.click();
            ExtentTestListener.logStep("Confirm clicked");

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}