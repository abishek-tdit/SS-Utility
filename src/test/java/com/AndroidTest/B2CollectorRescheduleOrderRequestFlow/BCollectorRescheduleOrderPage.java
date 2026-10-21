package com.AndroidTest.B2CollectorRescheduleOrderRequestFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BCollectorRescheduleOrderPage extends BaseClassMobile {

    public void rescheduleRequestorOrder() {

        try {

            // Scroll Down and Click Reschedule
            ExtentTestListener.logStep("Scrolling to Reschedule button...");
            scrollDown();
            WebElement rescheduleButton = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector().description(\"Reschedule\"))"));

            wait.until(ExpectedConditions.elementToBeClickable(rescheduleButton));
            rescheduleButton.click();

            ExtentTestListener.logStep("Reschedule button clicked.");

            // Select Reason - Requestor Not Available
            ExtentTestListener.logStep("Selecting Reschedule Reason...");

            WebElement reason = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Requestor Not Available")));

            reason.click();

            ExtentTestListener.logStep("Reason selected: Requestor Not Available");

            // Click Submit
            ExtentTestListener.logStep("Clicking Submit...");

            WebElement submitButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Submit")));

            submitButton.click();

            ExtentTestListener.logStep("Reschedule request submitted successfully.");

            //Ok popup
            WebElement okButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("OK")));

            okButton.click();

            ExtentTestListener.logStep("OK popup clicked successfully.");

        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("Failed to submit reschedule request: " + e.getMessage());
            throw new RuntimeException("Reschedule Request Flow Failed", e);
        }
    }
}