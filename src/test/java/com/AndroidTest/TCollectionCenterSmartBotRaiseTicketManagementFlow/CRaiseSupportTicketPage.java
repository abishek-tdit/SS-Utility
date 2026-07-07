package com.AndroidTest.TCollectionCenterSmartBotRaiseTicketManagementFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CRaiseSupportTicketPage extends BaseClassMobile {

    public void raiseSupportTicket() {

        try {

            //Raise Ticket
            WebElement raiseTicket = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Raise Ticket")));

            raiseTicket.click();

            System.out.println("Clicked Raise Ticket");

            // Click Subject Line Dropdown
            WebElement subjectLine = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath(
                                    "//android.widget.Button[@content-desc='Select subject line']")));
            subjectLine.click();

            System.out.println("Clicked Subject Line Dropdown");
            Thread.sleep(2000);


            // Select Application Issue
            WebElement appIssue = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Application Issue")));
            appIssue.click();

            System.out.println("Selected Subject : Application Issue");
            Thread.sleep(2000);


            // Enter Description
            WebElement descriptionBox = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.className("android.widget.EditText")));

            descriptionBox.click();
            descriptionBox.clear();
            descriptionBox.sendKeys("Application is  not working");

            System.out.println("Description Entered");
            Thread.sleep(2000);

            // Click Submit Ticket
            WebElement submitTicket = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Submit Ticket")));
            submitTicket.click();

            System.out.println("Submit Ticket Clicked");
            Thread.sleep(5000);

            // Click OK Popup
            WebElement okButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("OK")));
            okButton.click();

            System.out.println("OK Popup Clicked");
            Thread.sleep(3000);

            System.out.println("Ticket Raised Successfully");

            Thread.sleep(3000);

            // Click Back Button
            wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.className("android.widget.Button")))
                    .click();

            System.out.println("Back Button Clicked");
            Thread.sleep(3000);


        }
        catch (Exception e) {

            System.out.println("Failed to Raise Support Ticket");
            e.printStackTrace();
        }
    }
}