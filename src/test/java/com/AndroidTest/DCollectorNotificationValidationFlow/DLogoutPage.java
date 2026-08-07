package com.AndroidTest.DCollectorNotificationValidationFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DLogoutPage extends BaseClassMobile {

    AndroidDriver driver;
    WebDriverWait wait;

    public DLogoutPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void clearStorage() throws Exception {

        // Click PROFILE
        WebElement profile = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("PROFILE")));

        profile.click();
        ExtentTestListener.logStep("Clicked PROFILE");

        Thread.sleep(2000);

        // Scroll down until "Free up space" is visible
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))"
                                + ".scrollIntoView(new UiSelector().description(\"Free up space\"))"));

        ExtentTestListener.logStep("Scrolled to Free up space");

        // Click Free up space
        WebElement freeUpSpace = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Free up space")));

        freeUpSpace.click();
        ExtentTestListener.logStep("Clicked Free up space");

        Thread.sleep(2000);

        // Click Clear Storage
        WebElement clearStorage = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Clear Storage")));

        clearStorage.click();
        ExtentTestListener.logStep("Clicked Clear Storage");

        Thread.sleep(3000);


        // Click Clear Popup Button
        WebElement clearBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Clear")));

        clearBtn.click();
        ExtentTestListener.logStep("Clicked Clear Button");

        Thread.sleep(3000);
    }
}
