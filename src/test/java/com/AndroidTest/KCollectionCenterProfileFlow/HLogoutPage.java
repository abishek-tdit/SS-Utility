package com.AndroidTest.KCollectionCenterProfileFlow;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HLogoutPage {

    AndroidDriver driver;
    WebDriverWait wait;

    public HLogoutPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));


        // Scroll down and click Account
        System.out.println("Scrolling to Account...");

        WebElement account = driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))"
                                + ".scrollIntoView(new UiSelector().description(\"Account\"))"
                )
        );

        wait.until(ExpectedConditions.elementToBeClickable(account));
        account.click();

        System.out.println("Clicked Account");
    }

    public void clearStorage() throws Exception {

        // Scroll down and click Free up Space
        WebElement freeupSpace = driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))"
                                + ".scrollIntoView(new UiSelector().description(\"Free up Space\"))"));

        freeupSpace.click();
        System.out.println("Clicked Free up Space");

        Thread.sleep(2000);

        // Click Clear Storage
        WebElement clearStorage = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Clear Storage")));

        clearStorage.click();

        Thread.sleep(5000);

        driver.activateApp("com.smartsort.utilities");
        System.out.println("Clicked Clear Storage");

        Thread.sleep(2000);

        // Click Clear Popup
        WebElement clearBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Clear")));

        clearBtn.click();
        System.out.println("Clicked Clear Popup");

        Thread.sleep(3000);
    }
}