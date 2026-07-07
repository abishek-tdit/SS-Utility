package com.AndroidTest.KCollectionCenterProfileFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class EScreenModePage extends BaseClassMobile {

    public void changeScreenMode() throws Exception {

        try {

            // Click Dark Mode
            System.out.println("Clicking Dark Mode...");

            WebElement screenModeBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.Button\").instance(2)"
                            )
                    )
            );

            screenModeBtn.click();
            System.out.println("✅ Dark Mode Enabled");

            // Wait for 2 seconds
            Thread.sleep(2000);

            // Click again to switch back to Light Mode
            System.out.println("Clicking Light Mode...");

            WebElement lightModeBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.Button\").instance(2)"
                            )
                    )
            );

            lightModeBtn.click();
            System.out.println("✅ Light Mode Enabled");

        } catch (Exception e) {
            System.out.println("❌ Failed to change screen mode");
            e.printStackTrace();
            throw e;
        }
    }
}