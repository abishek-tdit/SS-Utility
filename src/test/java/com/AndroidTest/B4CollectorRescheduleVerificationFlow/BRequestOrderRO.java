package com.AndroidTest.B4CollectorRescheduleVerificationFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import Utility.BOrderDataReschedule;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class BRequestOrderRO extends BaseClassMobile {

    public void verifyRescheduledOrder() throws Exception {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // Click Request Orders (RO)
        WebElement requestOrders = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Request Orders (RO)")));

        requestOrders.click();
        ExtentTestListener.logStep("Request Orders (RO) clicked");

        // Get Order Number
        String orderNumber = BOrderDataReschedule.orderNumberReschedule;

        try {

            // Scroll and open the order
            WebElement order = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector().descriptionContains(\""
                                    + orderNumber + "\"))"));

            order.click();
            ExtentTestListener.logStep("Opened Order : " + orderNumber);

            // Wait until Order Details page is loaded
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.accessibilityId("Schedule Date")));

            // ==========================
            // Schedule Date
            // ==========================
            WebElement scheduleDate = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.accessibilityId(BOrderDataReschedule.scheduleDate)));

            String actualDate = scheduleDate.getAttribute("content-desc");

            // ==========================
            // Schedule Time
            // ==========================
            WebElement scheduleTime = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.accessibilityId(BOrderDataReschedule.scheduleTime)));

            String actualTime = scheduleTime.getAttribute("content-desc");

            // ==========================
            // Console
            // ==========================
            System.out.println("===================================");
            System.out.println("Expected Date : " + BOrderDataReschedule.scheduleDate);
            System.out.println("Actual Date   : " + actualDate);
            System.out.println("Expected Time : " + BOrderDataReschedule.scheduleTime);
            System.out.println("Actual Time   : " + actualTime);
            System.out.println("===================================");

            // ==========================
            // Verification
            // ==========================
            Assert.assertEquals(actualDate, BOrderDataReschedule.scheduleDate,
                    "Schedule Date Verification Failed");

            Assert.assertEquals(actualTime, BOrderDataReschedule.scheduleTime,
                    "Schedule Time Verification Failed");

            // ==========================
            // Extent Report
            // ==========================
            ExtentTestListener.logStep("Schedule Date Verified : " + actualDate);
            ExtentTestListener.logStep("Schedule Time Verified : " + actualTime);

        } catch (Exception e) {

            e.printStackTrace();

            Assert.fail("Verification Failed : " + e.getMessage());

        }
    }
}