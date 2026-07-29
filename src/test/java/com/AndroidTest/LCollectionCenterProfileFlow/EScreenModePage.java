package com.AndroidTest.LCollectionCenterProfileFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class EScreenModePage extends BaseClassMobile {

    public void changeScreenMode() throws Exception {

        try {

            // Click Dark Mode
            ExtentTestListener.logStep("Clicking Dark Mode...");

            WebElement screenModeBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.Button\").instance(2)")));

            screenModeBtn.click();
            ExtentTestListener.logStep("✅ Dark Mode Enabled");

            // Wait for 2 seconds
            Thread.sleep(2000);

            // Click again to switch back to Light Mode
            ExtentTestListener.logStep("Clicking Light Mode...");

            WebElement lightModeBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.Button\").instance(2)")));

            lightModeBtn.click();
            ExtentTestListener.logStep("✅ Light Mode Enabled");

        } catch (Exception e) {
            ExtentTestListener.logStep("❌ Failed to change screen mode");
            e.printStackTrace();
            throw e;
        }
    }
}