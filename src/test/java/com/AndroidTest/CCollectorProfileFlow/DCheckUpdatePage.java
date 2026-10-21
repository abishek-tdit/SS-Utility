package com.AndroidTest.CCollectorProfileFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DCheckUpdatePage extends BaseClassMobile {

    public void checkForUpdate() {

        try {

            ExtentTestListener.logStep("Scrolling to Check for update...");

            // Scroll until Check for update is visible
            scrollDown();
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector().description(\"Check for update\"))"));

            Thread.sleep(2000);

            // Click Check for update
            ExtentTestListener.logStep("Clicking Check for update...");

            WebElement checkUpdateBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Check for update")));

            checkUpdateBtn.click();

            ExtentTestListener.logStep("Check for update clicked");

            // Click OK popup
            ExtentTestListener.logStep("Waiting for OK popup...");

            WebElement okBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("OK")));

            okBtn.click();

            ExtentTestListener.logStep("OK popup clicked");

        }
        catch (Exception e) {

            ExtentTestListener.logStep("❌ Check Update Failed : " + e.getMessage());
            throw new RuntimeException("Check Update Flow Failed", e);
        }
    }
}