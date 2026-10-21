package com.AndroidTest.B4CollectorRescheduleVerificationFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import utilities.DOrderDataReschedule;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class BRescheduleOrder extends BaseClassMobile {

    public void verifyRescheduledOrder() throws Exception {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(30));

        try {

            // =========================================================
            // 1. Click Request Orders (RO)
            // =========================================================

            Thread.sleep(4000);
            WebElement requestOrders = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Request Orders (RO)")
                    )
            );

            requestOrders.click();

            ExtentTestListener.logStep(
                    "Request Orders (RO) clicked"
            );

            System.out.println(
                    "Request Orders (RO) clicked"
            );


            // =========================================================
            // 2. Get Saved Reschedule Data
            // =========================================================

            String orderNumber =
                    DOrderDataReschedule.orderNumberReschedule;

            String expectedDate =
                    DOrderDataReschedule.scheduleDate;

            String expectedTime =
                    DOrderDataReschedule.scheduleTime;


            // =========================================================
            // 3. Print Saved Data
            // =========================================================

            System.out.println("===================================");
            System.out.println("       SAVED RESCHEDULE DATA");
            System.out.println("===================================");
            System.out.println(
                    "Order Number  : [" + orderNumber + "]"
            );
            System.out.println(
                    "Schedule Date : [" + expectedDate + "]"
            );
            System.out.println(
                    "Schedule Time : [" + expectedTime + "]"
            );
            System.out.println("===================================");


            // =========================================================
            // 4. Validate Saved Data
            // =========================================================

            Assert.assertNotNull(
                    orderNumber,
                    "Order Number is NULL"
            );

            Assert.assertNotNull(
                    expectedDate,
                    "Schedule Date is NULL"
            );

            Assert.assertNotNull(
                    expectedTime,
                    "Schedule Time is NULL"
            );


            // =========================================================
            // 5. Find Rescheduled Order
            // =========================================================

            WebElement order = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiScrollable(" +
                                            "new UiSelector().scrollable(true)" +
                                            ")" +
                                            ".scrollIntoView(" +
                                            "new UiSelector().descriptionContains(\"" +
                                            orderNumber +
                                            "\")" +
                                            ")"
                            )
                    )
            );


            // =========================================================
            // 6. Open Rescheduled Order
            // =========================================================

            wait.until(
                    ExpectedConditions.elementToBeClickable(order)
            );

            order.click();

            ExtentTestListener.logStep(
                    "Opened Rescheduled Order : " + orderNumber
            );

            System.out.println(
                    "Opened Rescheduled Order : " + orderNumber
            );


            // =========================================================
            // 7. Wait for Order Details Page
            // =========================================================

            wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            AppiumBy.accessibilityId("Schedule Date")
                    )
            );

            System.out.println(
                    "Order Details page loaded successfully"
            );

            ExtentTestListener.logStep(
                    "Order Details page loaded successfully"
            );


            System.out.println("===================================");
            System.out.println("RESCHEDULE ORDER OPENED SUCCESSFULLY");
            System.out.println("===================================");
            System.out.println(
                    "Order Number  : " + orderNumber
            );
            System.out.println(
                    "Expected Date : " + expectedDate
            );
            System.out.println(
                    "Expected Time : " + expectedTime
            );
            System.out.println("===================================");

            driver.navigate().back();
            driver.navigate().back();


        } catch (Exception e) {

            e.printStackTrace();

            ExtentTestListener.logStep(
                    "Rescheduled Order Verification Failed : "
                            + e.getMessage()
            );

            Assert.fail(
                    "Verification Failed : "
                            + e.getMessage()
            );
        }
    }
}
