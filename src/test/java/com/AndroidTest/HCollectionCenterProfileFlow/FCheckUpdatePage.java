package com.AndroidTest.HCollectionCenterProfileFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FCheckUpdatePage extends BaseClassMobile {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    public void checkForUpdate() throws Exception {

        try {

            ExtentTestListener.logStep("Scrolling to Check for update...");

            // Scroll until "Check for update" is visible
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector().description(\"Check for update\"))"));

            // Click Check for update
            WebElement checkUpdateBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Check for update")));

            checkUpdateBtn.click();
            ExtentTestListener.logStep("✅ Clicked Check for update");

            // Wait for OK popup and click
            WebElement okBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("OK")));

            okBtn.click();
            ExtentTestListener.logStep("✅ Clicked OK");

        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("❌ Failed in Check for Update page: " + e.getMessage());
            throw e;
        }
    }
}