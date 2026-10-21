package com.AndroidTest.E3CollectorSmartBotRaiseTicketManagementFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BRaiseSupportTicketPage extends BaseClassMobile {

    public void raiseSupportTicket() {

        try {

            // Click Subject Line Dropdown
            WebElement subjectLine = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.Button[@content-desc='Select subject line']")));
            subjectLine.click();

            ExtentTestListener.logStep("Clicked Subject Line Dropdown");
            Thread.sleep(2000);

            // Select App Issue
            WebElement appIssue = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("App Issue")));

            appIssue.click();
            ExtentTestListener.logStep("Selected Subject : App Issue");

            Thread.sleep(2000);

            // Enter Description
            WebElement descriptionBox = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.className("android.widget.EditText")));

            descriptionBox.click();
            descriptionBox.clear();
            descriptionBox.sendKeys("app not working");

            ExtentTestListener.logStep("Description Entered");

            Thread.sleep(2000);

            // Click Submit Ticket
            WebElement submitTicket = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Submit Ticket")));

            submitTicket.click();

            ExtentTestListener.logStep("Submit Ticket Clicked");

            Thread.sleep(3000);

            // Click OK Popup
            WebElement okButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("OK")));
            okButton.click();

            ExtentTestListener.logStep("OK Popup Clicked");

            Thread.sleep(3000);

            ExtentTestListener.logStep("Ticket Raised Successfully");
            Thread.sleep(3000);
            // Click Back Button
            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.className("android.widget.Button")
            )).click();

            ExtentTestListener.logStep("Back Button Clicked");

            Thread.sleep(3000);

            ExtentTestListener.logStep("Returned to Home Page");

        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("❌ Failed to Raise Support Ticket");
            e.printStackTrace();
        }
    }
}