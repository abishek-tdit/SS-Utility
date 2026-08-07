package com.AndroidTest.J2CollectionCenterSmartBotRaiseTicketManagementFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DListOfTicketsPage extends BaseClassMobile {

    public void listOfTickets() {

        try {

            Thread.sleep(1000);

            // Scroll until "My Tickets" is visible
            ExtentTestListener.logStep("Scrolling to My Tickets...");

            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))" +
                                    ".scrollIntoView(new UiSelector().description(\"My Tickets\"));"));

            // Click My Tickets
            WebElement myTickets = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("My Tickets")));
            myTickets.click();

            ExtentTestListener.logStep("Clicked My Tickets.");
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
            Thread.sleep(2000);

        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("Error in List Of Tickets Flow: " + e.getMessage());
            e.printStackTrace();
        }
    }
}