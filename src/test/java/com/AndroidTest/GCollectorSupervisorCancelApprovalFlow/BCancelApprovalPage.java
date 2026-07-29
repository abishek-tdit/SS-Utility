package com.AndroidTest.GCollectorSupervisorCancelApprovalFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import Utility.OrderData;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BCancelApprovalPage extends BaseClassMobile {

    public void openCancelledOrders() throws Exception {

        //Click Request Orders
        WebElement requestOrders = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Request Orders")));

        requestOrders.click();

        ExtentTestListener.logStep("Request Orders clicked");

        Thread.sleep(2000);

        // Swipe Left 3 times
        for (int i = 0; i < 3; i++) {

            driver.executeScript(
                    "mobile: swipeGesture",
                    java.util.Map.of(
                            "left", 100,
                            "top", 250,
                            "width", 500,
                            "height", 150,
                            "direction", "left",
                            "percent", 0.95));

            ExtentTestListener.logStep("Tab Swipe Left : " + (i + 1));

            Thread.sleep(1500);
        }

        // Click Canceled Tab
        WebElement cancelledTab = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath(
                                "//android.view.View[contains(@content-desc,'Cancelled')]")));

        cancelledTab.click();

        ExtentTestListener.logStep("Cancelled Tab clicked");
        Thread.sleep(3000);


        // Click Approve Cancel
        String orderNumber = OrderData.orderNumber;

        driver.findElement(
                AppiumBy.xpath(
                        "//android.view.View[contains(@content-desc,'" + orderNumber + "')]"
                )
        );

        WebElement approveCancel = driver.findElement(
                AppiumBy.xpath("//android.view.View[@content-desc='Approve Cancel']")
        );

        approveCancel.click();

        ExtentTestListener.logStep("Approve Cancel clicked for Order : AB-RO-" + orderNumber);

        Thread.sleep(2000);

        // Select Reason
        WebElement reason = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Unable to reach the requestor")));

        reason.click();

        ExtentTestListener.logStep("Cancellation Reason Selected");

        Thread.sleep(2000);

        // Click Submit
        WebElement submitBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Submit")));

        submitBtn.click();

        ExtentTestListener.logStep("Submit clicked");

        Thread.sleep(3000);

        // Click OK Popup
        WebElement okBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("OK")));

        okBtn.click();

        ExtentTestListener.logStep("OK Popup clicked");
        Thread.sleep(3000);
    }
}