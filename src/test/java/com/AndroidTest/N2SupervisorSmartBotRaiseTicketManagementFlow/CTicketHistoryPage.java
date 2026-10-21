package com.AndroidTest.N2SupervisorSmartBotRaiseTicketManagementFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CTicketHistoryPage extends BaseClassMobile {

    public void TicketHistory() {

        try {

            ExtentTestListener.logStep("Scrolling to Ticket History...");

            // Scroll until Ticket History is visible
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector().descriptionContains(\"Ticket History\"));"));

            // Click Ticket History
            WebElement ticketHistory = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Ticket History\nPending resolution")));

            ticketHistory.click();

            ExtentTestListener.logStep("Ticket History clicked successfully.");
            Thread.sleep(3000);

            // Click View Ticket Details
            WebElement viewDetails = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().descriptionContains(\"View Ticket Details\")")));
            viewDetails.click();

            ExtentTestListener.logStep("Clicked View Ticket Details.");
            Thread.sleep(3000);

            // Click Back to List
            WebElement backToList = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Back to List")));
            backToList.click();

            ExtentTestListener.logStep("Clicked Back to List.");
            Thread.sleep(2000);

//            // Click Completed Tab
//            WebElement completedTab = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            AppiumBy.androidUIAutomator(
//                                    "new UiSelector().description(\"Completed Tab 2 of 2\")")));
//            completedTab.click();
//           ExtentTestListener.logStep("Clicked Completed Tab.");
//
//            // Wait 2 seconds
//            Thread.sleep(2000);

            // Click Back to Home Screen button
            WebElement backHome = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.className("android.widget.Button")));
            backHome.click();

            ExtentTestListener.logStep("Clicked Back to Home Screen button.");
            driver.navigate().back();
            Thread.sleep(2000);

        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("Error in List Of Tickets Flow: " + e.getMessage());
            e.printStackTrace();
        }
    }
}