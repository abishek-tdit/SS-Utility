package com.AndroidTest.E3CollectorSmartBotRaiseTicketManagementFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ASmartBotPage extends BaseClassMobile {

    public void openRaiseTicket() {

        try {

            //=========================================================
            // Click SmartBot Icon
            // =========================================================
            By smartBotIconLocator = AppiumBy.androidUIAutomator(
                    "new UiSelector().className(\"android.widget.ImageView\").instance(11)");

            WebElement smartBotIcon = wait.until(
                    ExpectedConditions.elementToBeClickable(smartBotIconLocator));

            smartBotIcon.click();

            ExtentTestListener.logStep("SmartBot icon clicked successfully.");

            Thread.sleep(3000);

            // Click Raise Ticket
            WebElement raiseTicket = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Raise Ticket")));
            raiseTicket.click();

            ExtentTestListener.logStep("✅ Clicked Raise Ticket");
        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("❌ Failed in SmartBot Ticket Management Flow");
            e.printStackTrace();
        }
    }
}