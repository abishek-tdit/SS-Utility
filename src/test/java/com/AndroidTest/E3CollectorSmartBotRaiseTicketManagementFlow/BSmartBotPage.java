package com.AndroidTest.E3CollectorSmartBotRaiseTicketManagementFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BSmartBotPage extends BaseClassMobile {

    public void openRaiseTicket() {

        try {

            WebElement smartBotIcon = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.ImageView\").instance(7)")
                    )
            );

            smartBotIcon.click();

            ExtentTestListener.logStep("✅ Clicked SmartBot Logo");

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