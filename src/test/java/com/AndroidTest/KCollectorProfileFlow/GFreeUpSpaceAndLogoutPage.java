package com.AndroidTest.KCollectorProfileFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GFreeUpSpaceAndLogoutPage extends BaseClassMobile {

    public void freeUpSpaceAndLogout() throws Exception {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Click Free up space
        WebElement freeUpSpace = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Free up space")));
        freeUpSpace.click();
        ExtentTestListener.logStep("Free up space clicked");

        // Click Clear Cache
        WebElement clearCache = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Clear Cache")));
        clearCache.click();
        ExtentTestListener.logStep("Clear Cache clicked");
        Thread.sleep(6000);

        // Click Free up space again
        freeUpSpace = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Free up space")));
        freeUpSpace.click();
        ExtentTestListener.logStep("Free up space clicked again");

        // Click Clear Storage
        WebElement clearStorage = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Clear Storage")
                )
        );
        clearStorage.click();
        ExtentTestListener.logStep("Clear Storage clicked");

        // Click Clear popup
        WebElement clearBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Clear")
                )
        );
        clearBtn.click();
        ExtentTestListener.logStep("Clear popup clicked");

        // Wait for app to return to Login page
        Thread.sleep(5000);

        ExtentTestListener.logStep("Successfully logged out and returned to Login page");
    }
}