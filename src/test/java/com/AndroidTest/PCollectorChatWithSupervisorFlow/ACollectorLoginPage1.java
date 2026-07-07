package com.AndroidTest.PCollectorChatWithSupervisorFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ACollectorLoginPage1 extends BaseClassMobile {

    public void login(String mobileNumber, String password) throws InterruptedException {

        try {

            // Mobile Number
            System.out.println("Entering Mobile Number...");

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

            // Password
            System.out.println("Entering Password...");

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

            driver.hideKeyboard();

            // Sign In
            System.out.println("Clicking Sign In Button...");

            WebElement signInButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Sign In")
                    )
            );

            signInButton.click();

            System.out.println("Login Button Clicked Successfully");

        }
        catch (Exception e) {

            System.out.println("Login Failed : " + e.getMessage());
            throw new RuntimeException("Login Flow Failed", e);
        }
    }
}