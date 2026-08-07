package com.AndroidTest.ICollectionCenterNotificationValidationFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CLogoutPage extends BaseClassMobile {

    AndroidDriver driver;
    WebDriverWait wait;

    public CLogoutPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void clearStorage() throws Exception {

        // Scroll down once
        driver.executeScript(
                "mobile: swipeGesture",
                java.util.Map.of(
                        "left", 300,
                        "top", 500,
                        "width", 200,
                        "height", 800,
                        "direction", "up",
                        "percent", 0.8));

        Thread.sleep(2000);

        // Click Account
        WebElement account = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Account")));

        account.click();

        ExtentTestListener.logStep("Clicked Account");

        // Scroll down and click Free up Space
        WebElement freeupSpace = driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))"
                                + ".scrollIntoView(new UiSelector().description(\"Free up Space\"))"));

        freeupSpace.click();
        ExtentTestListener.logStep("Clicked Free up Space");

        Thread.sleep(2000);

        // Click Clear Storage
        WebElement clearStorage = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Clear Storage")));

        clearStorage.click();

        Thread.sleep(5000);

        driver.activateApp("com.smartsort.utilities");
        ExtentTestListener.logStep("Clicked Clear Storage");

        Thread.sleep(2000);

        // Click Clear Popup
        WebElement clearBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Clear")));

        clearBtn.click();
        ExtentTestListener.logStep("Clicked Clear Popup");

        Thread.sleep(3000);
    }
}