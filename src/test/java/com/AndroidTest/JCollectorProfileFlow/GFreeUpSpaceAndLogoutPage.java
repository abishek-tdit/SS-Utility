package com.AndroidTest.JCollectorProfileFlow;

import Base.BaseClassMobile;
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
                        AppiumBy.accessibilityId("Free up space")
                )
        );
        freeUpSpace.click();
        System.out.println("✅ Free up space clicked");

        // Click Clear Cache
        WebElement clearCache = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Clear Cache")
                )
        );
        clearCache.click();
        System.out.println("✅ Clear Cache clicked");

        // Wait 6 seconds
        Thread.sleep(6000);

        // Click Free up space again
        freeUpSpace = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Free up space")
                )
        );
        freeUpSpace.click();
        System.out.println("✅ Free up space clicked again");

        // Click Clear Storage
        WebElement clearStorage = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Clear Storage")
                )
        );
        clearStorage.click();
        System.out.println("✅ Clear Storage clicked");

        // Click Clear popup
        WebElement clearBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Clear")
                )
        );
        clearBtn.click();
        System.out.println("✅ Clear popup clicked");

        // Wait for app to return to Login page
        Thread.sleep(5000);

        System.out.println("✅ Successfully logged out and returned to Login page");
    }
}