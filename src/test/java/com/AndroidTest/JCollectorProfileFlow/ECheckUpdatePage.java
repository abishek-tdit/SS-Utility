package com.AndroidTest.JCollectorProfileFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ECheckUpdatePage extends BaseClassMobile {

    public void checkForUpdate() {

        try {

            System.out.println("Scrolling to Check for update...");

            // Scroll until Check for update is visible
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector().description(\"Check for update\"))"
                    )
            );

            Thread.sleep(2000);

            // Click Check for update
            System.out.println("Clicking Check for update...");

            WebElement checkUpdateBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Check for update")
                    )
            );

            checkUpdateBtn.click();

            System.out.println("✅ Check for update clicked");

            // Click OK popup
            System.out.println("Waiting for OK popup...");

            WebElement okBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("OK")
                    )
            );

            okBtn.click();

            System.out.println("✅ OK popup clicked");

        } catch (Exception e) {

            System.out.println("❌ Check Update Failed : " + e.getMessage());
            throw new RuntimeException("Check Update Flow Failed", e);
        }
    }
}