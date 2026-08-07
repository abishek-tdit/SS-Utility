package com.AndroidTest.A1CollectorCancellingRequestorsOrderFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CCancelOrderPage extends BaseClassMobile {

    public void cancelOrder() throws Exception {

        try {

            ExtentTestListener.logStep("Scrolling to Cancel Order...");

            //Scroll until Cancel Order is visible
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector().description(\"Cancel Order\"))"));

            Thread.sleep(2000);

            //Click Cancel Order
            WebElement cancelOrder = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Cancel Order")));

            cancelOrder.click();
            ExtentTestListener.logStep("Cancel Order clicked");

            Thread.sleep(2000);

            //Select Reason
            WebElement cancelReason = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Materials Given to Another Party")
                    )
            );

            cancelReason.click();
            ExtentTestListener.logStep("Cancel Reason Selected");

            Thread.sleep(2000);

            //Click Submit
            WebElement submitBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Submit")
                    )
            );

            submitBtn.click();
            ExtentTestListener.logStep("Submit clicked");

            //Wait for success popup
            Thread.sleep(2000);

            //Click OK popup
            WebElement okBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("OK")
                    )
            );

            okBtn.click();
            ExtentTestListener.logStep("OK Popup clicked");

            Thread.sleep(3000);

            ExtentTestListener.logStep("Order Cancelled Successfully");

        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("❌ Cancel Order Flow Failed : " + e.getMessage());
            throw e;
        }
    }
}