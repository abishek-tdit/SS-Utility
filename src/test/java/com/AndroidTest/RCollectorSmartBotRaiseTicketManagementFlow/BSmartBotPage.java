package com.AndroidTest.RCollectorSmartBotRaiseTicketManagementFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BSmartBotPage extends BaseClassMobile {

    public void openRaiseTicket() {

        try {

            WebElement smartBotLogo = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath(
                                    "//android.widget.FrameLayout[@resource-id='android:id/content']" +
                                            "/android.widget.FrameLayout/android.widget.FrameLayout" +
                                            "/android.view.View/android.view.View/android.view.View" +
                                            "/android.view.View/android.view.View/android.view.View" +
                                            "/android.widget.ImageView[4]"
                            )
                    )
            );

            smartBotLogo.click();

            System.out.println("✅ Clicked SmartBot Logo");

            // Click Raise Ticket
            WebElement raiseTicket = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Raise Ticket")
                    )
            );

            raiseTicket.click();

            System.out.println("✅ Clicked Raise Ticket");

        } catch (Exception e) {

            System.out.println("❌ Failed in SmartBot Ticket Management Flow");
            e.printStackTrace();
        }
    }
}