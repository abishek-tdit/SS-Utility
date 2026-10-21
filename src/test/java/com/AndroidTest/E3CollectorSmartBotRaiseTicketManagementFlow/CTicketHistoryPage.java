package com.AndroidTest.E3CollectorSmartBotRaiseTicketManagementFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CTicketHistoryPage extends BaseClassMobile {

    public void openTicketHistory() throws Exception {

        try {

            // Scroll to Ticket History
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector().description(\"Ticket history\"))"));

            // Click Ticket History
            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.accessibilityId("Ticket history"))).click();

            ExtentTestListener.logStep("Clicked Ticket History");

            Thread.sleep(3000);

            // Click First Ticket
            WebElement firstTicket = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("(//android.view.View[contains(@content-desc,'View Ticket Details')])[1]")));

            firstTicket.click();

            ExtentTestListener.logStep("Clicked First Ticket");
            Thread.sleep(3000);

            // Scroll inside ticket
            try {
                driver.findElement(
                        AppiumBy.androidUIAutomator(
                                "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"
                        )
                );
            }
            catch (Exception ignored) {
            }

            Thread.sleep(2000);

            // Back To List
            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.accessibilityId("Back to List")
            )).click();

            ExtentTestListener.logStep("Clicked Back To List");

            Thread.sleep(3000);

            // Click Completed Tab
            WebElement completedTab = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().descriptionContains(\"Completed\")")));
            completedTab.click();

            ExtentTestListener.logStep("Clicked Completed Tab");
            Thread.sleep(5000);

//            // Click First Ticket
//            WebElement firstTicket1 = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            AppiumBy.xpath("(//android.view.View[contains(@content-desc,'View Ticket Details')])[1]")));
//
//            firstTicket1.click();
//
//            ExtentTestListener.logStep("Clicked First Ticket");
//            Thread.sleep(3000);
//
//            // Scroll inside ticket
//            try {
//                driver.findElement(
//                        AppiumBy.androidUIAutomator(
//                                "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"
//                        )
//                );
//            }
//            catch (Exception ignored) {
//            }
//
//            Thread.sleep(2000);
//
//            // Back To List
//            wait.until(ExpectedConditions.elementToBeClickable(
//                    AppiumBy.accessibilityId("Back to List")
//            )).click();
//
//            ExtentTestListener.logStep("Clicked Back To List");

            Thread.sleep(3000);



            driver.navigate().back();
            ExtentTestListener.logStep("Navigated Back");

        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("Failed in Ticket History Flow");
            e.printStackTrace();
            throw e;
        }
    }
}