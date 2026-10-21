package com.AndroidTest.A1RequestorOrderPlacingFlow;

import Base.BasePage;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class ALoginPage extends BasePage {

    // Constructor
    public ALoginPage(AndroidDriver driver) {
        super(driver);
    }

    // =========================================================
    // LOCATORS
    // =========================================================

    // New locator
    private final By I_HAVE_ACCOUNT =
            AppiumBy.accessibilityId("I have an Account");

    private final By MOBILE =
            By.xpath("(//android.widget.EditText)[1]");

    private final By PASSWORD =
            By.xpath("(//android.widget.EditText)[2]");

    private final By LOGIN =
            AppiumBy.accessibilityId("LOGIN");


    // =========================================================
    // LOGIN
    // =========================================================

    public void login(String mobileNo, String passwordText) {

        // Click "I have an Account"
        click(I_HAVE_ACCOUNT);

        ExtentTestListener.logStep("I Have an Account Button Clicked");

        if (ExtentTestListener.getTest() != null) {
            ExtentTestListener.getTest().pass(
                    "I Have an Account button clicked"
            );
        }

        // Enter Mobile Number
        sendKeys(MOBILE, mobileNo);

        ExtentTestListener.logStep("Mobile Number Entered");

        // Enter Password
        sendKeys(PASSWORD, passwordText);

        ExtentTestListener.logStep("Password Entered");

        // Hide Keyboard
        hideKeyboard();

        // Click Login
        click(LOGIN);

        ExtentTestListener.logStep("Login Button Clicked");
    }
}
