package com.AndroidTest.KCollectionCenterProfileFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BAccountPage extends BaseClassMobile {

    public void clickAccount() {

        try {

            System.out.println("Scrolling to Account...");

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

            System.out.println("Account clicked successfully.");

        } catch (Exception e) {

            System.out.println("Failed to click Account: " + e.getMessage());
            throw new RuntimeException("Account click failed", e);
        }
    }
}