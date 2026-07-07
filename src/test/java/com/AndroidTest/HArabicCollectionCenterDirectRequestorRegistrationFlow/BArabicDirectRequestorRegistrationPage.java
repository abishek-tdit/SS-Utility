package com.AndroidTest.HArabicCollectionCenterDirectRequestorRegistrationFlow;

import Base.BaseClassMobile;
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
            System.out.println("Direct Requestor Registration clicked");


            // Click District dropdown
            WebElement districtDropdown = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("الحي *")));
            districtDropdown.click();
            System.out.println("District dropdown clicked");


            // Select District
            WebElement districtOption = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("اشبيليه")));
            districtOption.click();
            System.out.println("District selected: اشبيليه");

            Thread.sleep(2000);


            // First Name
            WebElement firstName = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[1]")));

            firstName.click();
            firstName.clear();
            firstName.sendKeys("راميش");

            System.out.println("First Name Actual Value : " + firstName.getText());


            // Last Name
            WebElement lastName = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[3]")));

            lastName.click();
            lastName.clear();
            lastName.sendKeys("كومار");

            System.out.println("Last Name Actual Value : " + lastName.getText());

            hideKeyboardIfVisible();


            // Gender Dropdown
            WebElement genderDropdown = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.Button[contains(@content-desc,'الجنس')]")));

            genderDropdown.click();

            System.out.println("Gender dropdown clicked");

            // Male Option
            WebElement maleOption = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("ذكر")));

            maleOption.click();

            System.out.println("Male selected");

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
            mobileNumber.sendKeys("0551010090");

            System.out.println("Mobile Number entered");

            // Password
            WebElement password = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[4]")));

            password.click();
            password.clear();
            password.sendKeys("Admin@194");

            System.out.println("Password entered");


            // Confirm Password
            WebElement confirmPassword = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[5]")));

            confirmPassword.click();
            confirmPassword.clear();
            confirmPassword.sendKeys("Admin@194");

            System.out.println("Confirm Password entered");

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

            System.out.println("IBAN entered");

            hideKeyboardIfVisible();

            // BIC
            WebElement bic = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[7]")));

            bic.click();
            bic.clear();
            bic.sendKeys("SMARTSRT");

            System.out.println("BIC entered");

            hideKeyboardIfVisible();

            // Beneficiary Name (Arabic)
            WebElement beneficiaryName = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[8]")));

            beneficiaryName.click();
            beneficiaryName.clear();
            beneficiaryName.sendKeys("راميش كومار");

            System.out.println("Beneficiary Name entered");

            hideKeyboardIfVisible();

            // Send OTP
            WebElement sendOTP = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("أرسل رمز المرور")));

            sendOTP.click();
            System.out.println("Send OTP clicked");


            // Wait for manual OTP entry
            System.out.println("⏳ Waiting 30 seconds for manual OTP entry...");
            Thread.sleep(30000);

            // Send
            WebElement sendButton = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.Button[@content-desc='إرسال']")));

            sendButton.click();
            System.out.println("Send clicked");

            // Confirm
            WebElement confirmButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("تأكيد")));

            confirmButton.click();
            System.out.println("Confirm clicked");

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}