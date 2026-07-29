package com.AndroidTest.LCollectionCenterProfileFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BAccountPage extends BaseClassMobile {

    public void clickAccount() {

        try {

            ExtentTestListener.logStep("Scrolling to Account...");

            // Scroll until "Account" is visible
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector().description(\"Account\"))"
                    )
            );

            // Click Account
            WebElement account = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Account")
                    )
            );

            account.click();

            ExtentTestListener.logStep("Account clicked successfully.");

        } catch (Exception e) {

            ExtentTestListener.logStep("Failed to click Account: " + e.getMessage());
            throw new RuntimeException("Account click failed", e);
        }
    }
}