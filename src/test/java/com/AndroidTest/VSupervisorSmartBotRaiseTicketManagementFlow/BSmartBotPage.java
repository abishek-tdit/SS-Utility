package com.AndroidTest.VSupervisorSmartBotRaiseTicketManagementFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BSmartBotPage extends BaseClassMobile {

    public void openSmartBot() {

        try {
            // Click SmartBot Icon
            System.out.println("Clicking SmartBot Icon...");

            WebElement smartBotIcon = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.ImageView\").instance(8)"
                            )));

            smartBotIcon.click();

            System.out.println("SmartBot Opened Successfully");

        }
        catch (Exception e) {

            System.out.println("Failed to Open SmartBot: " + e.getMessage());
            throw new RuntimeException("SmartBot Open Failed", e);
        }
    }
}