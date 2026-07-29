package com.AndroidTest.ACollectorUtilityOrderCompleteFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;

public class HLogoutPage extends BaseClassMobile {

    AndroidDriver driver;

    public HLogoutPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public void clearStorage() throws Exception {

        // Click PROFILE
        WebElement profile = waitUntilClickable(
                AppiumBy.accessibilityId("PROFILE"), 20);

        profile.click();
        ExtentTestListener.logStep("Clicked PROFILE");

        // Scroll down until "Free up space" is visible
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))"
                                + ".scrollIntoView(new UiSelector().description(\"Free up space\"))"));

        ExtentTestListener.logStep("Scrolled to Free up space");

        // Click Free up space
        WebElement freeUpSpace = waitUntilClickable(
                AppiumBy.accessibilityId("Free up space"), 20);

        freeUpSpace.click();
        ExtentTestListener.logStep("Clicked Free up space");

        // Click Clear Storage
        WebElement clearStorage = waitUntilClickable(
                AppiumBy.accessibilityId("Clear Storage"), 20);

        clearStorage.click();
        ExtentTestListener.logStep("Clicked Clear Storage");

        // Click Clear Popup Button
        WebElement clearBtn = waitUntilClickable(
                AppiumBy.accessibilityId("Clear"), 20);

        clearBtn.click();
        ExtentTestListener.logStep("Clicked Clear Button");
    }
}