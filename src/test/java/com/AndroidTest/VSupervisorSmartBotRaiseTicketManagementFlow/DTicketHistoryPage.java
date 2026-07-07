package com.AndroidTest.VSupervisorSmartBotRaiseTicketManagementFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DTicketHistoryPage extends BaseClassMobile {

    public void TicketHistory() {

        try {

            System.out.println("Scrolling to Ticket History...");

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

            System.out.println("Ticket History clicked successfully.");
            Thread.sleep(3000);

            // Click View Ticket Details
            WebElement viewDetails = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().descriptionContains(\"View Ticket Details\")")));
            viewDetails.click();

            System.out.println("Clicked View Ticket Details.");
            Thread.sleep(3000);

            // Click Back to List
            WebElement backToList = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Back to List")));
            backToList.click();

            System.out.println("Clicked Back to List.");
            Thread.sleep(2000);

//            // Click Completed Tab
//            WebElement completedTab = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            AppiumBy.androidUIAutomator(
//                                    "new UiSelector().description(\"Completed Tab 2 of 2\")")));
//            completedTab.click();
//            System.out.println("Clicked Completed Tab.");
//
//            // Wait 2 seconds
//            Thread.sleep(2000);

            // Click Back to Home Screen button
            WebElement backHome = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.className("android.widget.Button")));
            backHome.click();

            System.out.println("Clicked Back to Home Screen button.");
            Thread.sleep(2000);

        }
        catch (Exception e) {
            System.out.println("Error in List Of Tickets Flow: " + e.getMessage());
            e.printStackTrace();
        }
    }
}