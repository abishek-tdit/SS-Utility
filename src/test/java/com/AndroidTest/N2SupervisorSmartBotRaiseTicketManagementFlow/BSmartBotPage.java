package com.AndroidTest.N2SupervisorSmartBotRaiseTicketManagementFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BSmartBotPage extends BaseClassMobile {

    public void openSmartBot() {

        try {
            // Click SmartBot Icon
            ExtentTestListener.logStep("Clicking SmartBot Icon...");

            WebElement smartBotIcon = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.ImageView\").instance(8)"
                            )));

            smartBotIcon.click();

            ExtentTestListener.logStep("SmartBot Opened Successfully");

        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("Failed to Open SmartBot: " + e.getMessage());
            throw new RuntimeException("SmartBot Open Failed", e);
        }
    }
}