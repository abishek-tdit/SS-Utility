package com.AndroidTest.G2ArabicCollectionCenterDirectRequestorRegistrationFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AArabicLoginPage extends BaseClassMobile {

    public void login(String mobileNumber, String password) {

        try {

            // Click Arabic Language
            WebElement arabicLanguage = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("العربية")));

            arabicLanguage.click();
            ExtentTestListener.logStep("Arabic Language Selected");

            Thread.sleep(1000);

            // Enter Mobile Number
            WebElement mobileField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.EditText\").instance(0)"
                            )
                    )
            );

            mobileField.click();
            mobileField.clear();
            mobileField.sendKeys(mobileNumber);

            ExtentTestListener.logStep("Mobile Number Entered");

            // Enter Password
            WebElement passwordField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.EditText\").instance(1)"
                            )
                    )
            );

            passwordField.click();
            passwordField.clear();
            passwordField.sendKeys(password);

            ExtentTestListener.logStep("Password Entered");

            try {
                driver.hideKeyboard();
            } catch (Exception e) {
                ExtentTestListener.logStep("Keyboard not visible");
            }

            // Click Sign In
            WebElement signInButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.Button[@content-desc='تسجيل الدخول']")
                    )
            );

            signInButton.click();

            ExtentTestListener.logStep("Arabic Sign In Button Clicked Successfully");

            } catch (Exception e) {

            ExtentTestListener.logStep("❌ Arabic Login Failed");
            e.printStackTrace();
            throw new RuntimeException("Arabic Login Flow Failed", e);
        }
    }
}