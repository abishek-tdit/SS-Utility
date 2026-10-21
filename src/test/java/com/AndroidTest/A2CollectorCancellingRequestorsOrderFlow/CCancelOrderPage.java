package com.AndroidTest.A2CollectorCancellingRequestorsOrderFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CCancelOrderPage extends BaseClassMobile {

    public void cancelOrder() throws Exception {

        try {

            ExtentTestListener.logStep("Waiting for Cancel Order...");

            // =====================================================
            // Click Cancel Order
            // =====================================================
            scrollDown();
            scrollDown();
            WebElement cancelOrder = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Cancel Order")
                    )
            );

            cancelOrder.click();

            ExtentTestListener.logStep("Cancel Order clicked");

            Thread.sleep(2000);

            // =====================================================
            // Select Cancel Reason
            // =====================================================

            WebElement cancelReason = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId(
                                    "Materials Given to Another Party"
                            )
                    )
            );

            cancelReason.click();

            ExtentTestListener.logStep("Cancel Reason Selected");

            Thread.sleep(2000);

            // =====================================================
            // Click Submit
            // =====================================================

            WebElement submitBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Submit")
                    )
            );

            submitBtn.click();

            ExtentTestListener.logStep("Submit clicked");

            Thread.sleep(2000);

            // =====================================================
            // Click OK Popup
            // =====================================================

            WebElement okBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("OK")
                    )
            );

            okBtn.click();

            ExtentTestListener.logStep("OK Popup clicked");

            Thread.sleep(3000);

            ExtentTestListener.logStep("Order Cancelled Successfully");

        } catch (Exception e) {

            ExtentTestListener.logStep(
                    "❌ Cancel Order Flow Failed : " + e.getMessage()
            );

            throw e;
        }
    }
}