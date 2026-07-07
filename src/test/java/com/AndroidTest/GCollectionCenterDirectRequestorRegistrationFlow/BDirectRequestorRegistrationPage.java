package com.AndroidTest.GCollectionCenterDirectRequestorRegistrationFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BDirectRequestorRegistrationPage extends BaseClassMobile {

    public void clickDirectRequestorRegistration() {

        try {
            // Scroll down to Direct Requestor Registration
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))" +
                                    ".scrollIntoView(new UiSelector().description(\"Direct Requestor Registration\"))"
                    )
            );

            // Click Direct Requestor Registration
            WebElement directRequestorRegistration = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Direct Requestor Registration")
                    )
            );

            directRequestorRegistration.click();

            System.out.println("Direct Requestor Registration clicked");


            // Click District Dropdown
            WebElement districtDropdown = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Select District *")
                    )
            );
            districtDropdown.click();

            System.out.println("District dropdown clicked");

            // Select District - Ishbiliyah
            WebElement district = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Ishbiliyah")
                    )
            );
            district.click();

            System.out.println("District selected: Ishbiliyah");


            // First Name
            WebElement firstName = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.EditText\").instance(0)"
                            )
                    )
            );
            firstName.click();
            firstName.sendKeys("Ramesh");

            System.out.println("First Name entered: Ramesh");

            // Last Name
            WebElement lastName = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.EditText\").instance(2)"
                            )
                    )
            );
            lastName.click();
            lastName.sendKeys("kumar");

            System.out.println("Last Name entered: kumar");

            // Hide keyboard
            try {
                driver.hideKeyboard();
            } catch (Exception e) {
                System.out.println("Keyboard not visible");
            }

            Thread.sleep(1000);

            // Scroll down a little
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"
                    )
            );

            Thread.sleep(2000);

            // Click Gender Dropdown
            WebElement genderDropdown = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Gender *")
                    )
            );

            genderDropdown.click();

            System.out.println("✅ Gender dropdown clicked");

            // Select Male
            WebElement male = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Male")
                    )
            );

            male.click();

            System.out.println("✅ Male selected");

            // Mobile Number
            WebElement mobileNumber = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[3]")
                    )
            );
            mobileNumber.click();
            mobileNumber.clear();
            mobileNumber.sendKeys("0510100056");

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

            // IBAN
            WebElement iban = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[6]")));
            iban.click();
            iban.clear();
            iban.sendKeys("SA0380000000608010167519");

            System.out.println("IBAN entered");

            // BIC
            WebElement bic = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[7]")));
            bic.click();
            bic.clear();
            bic.sendKeys("SMARTSRT");

            System.out.println("BIC entered");

            try {
                driver.hideKeyboard();
            } catch (Exception e) {
                System.out.println("Keyboard not visible");
            }

            Thread.sleep(1000);

            // Beneficiary Name
            WebElement beneficiaryName = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[8]")));
            beneficiaryName.click();
            beneficiaryName.clear();
            beneficiaryName.sendKeys("Ramesh Kumar");

            System.out.println("Beneficiary Name entered");

            // Hide Keyboard
            try {
                driver.hideKeyboard();
            } catch (Exception e) {
                System.out.println("Keyboard not visible");
            }

            Thread.sleep(1000);


            // Click Send OTP
            WebElement sendOTP = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Send OTP")));

            sendOTP.click();

            System.out.println("✅ Send OTP clicked");

            System.out.println("⏳ Waiting 30 seconds for manual OTP entry...");

            // Wait 30 seconds for manual OTP entry
            Thread.sleep(30000);


            //Submit
            WebElement submitButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Submit")
                    )
            );

            submitButton.click();

            System.out.println("✅ Submit button clicked");


            //OK-POPUP
            WebElement okButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("OK")
                    )
            );

            okButton.click();

            System.out.println("✅ OK popup clicked");



        } catch (Exception e) {
            System.out.println("Failed to enter registration details");
            e.printStackTrace();
        }
    }
}