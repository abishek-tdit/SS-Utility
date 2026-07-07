package com.AndroidTest.RCollectorSmartBotRaiseTicketManagementFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DTicketHistoryPage extends BaseClassMobile {

    public void openTicketHistory() throws Exception {

        try {

            // Scroll to Ticket History
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector().description(\"Ticket history\"))"
                    )
            );

            // Click Ticket History
            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.accessibilityId("Ticket history")
            )).click();

            System.out.println("Clicked Ticket History");

            Thread.sleep(3000);

            // Click First Ticket
            WebElement firstTicket = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("(//android.view.View[contains(@content-desc,'View Ticket Details')])[1]")
                    )
            );

            firstTicket.click();

            System.out.println("Clicked First Ticket");

            Thread.sleep(3000);

            // Scroll inside ticket
            try {
                driver.findElement(
                        AppiumBy.androidUIAutomator(
                                "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"
                        )
                );
            } catch (Exception ignored) {
            }

            Thread.sleep(2000);

            // Back To List
            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.accessibilityId("Back to List")
            )).click();

            System.out.println("Clicked Back To List");

            Thread.sleep(3000);

            // Click Completed Tab
            WebElement completedTab = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().descriptionContains(\"Completed\")"
                            )
                    )
            );

            completedTab.click();

            System.out.println("✅ Clicked Completed Tab");

            // Wait for Completed list to load
            Thread.sleep(5000);

//            // Try scrolling slightly (if needed)
//            try {
//                driver.findElement(
//                        AppiumBy.androidUIAutomator(
//                                "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"
//                        )
//                );
//            } catch (Exception ignored) {
//            }
//
//            Thread.sleep(2000);
//
//            // Get all completed tickets
//            List<WebElement> completedTickets = driver.findElements(
//                    AppiumBy.xpath("//android.view.View[contains(@content-desc,'View Ticket Details')]")
//            );
//
//            if (completedTickets.isEmpty()) {
//                throw new Exception("No Completed Tickets Found.");
//            }
//
//            completedTickets.get(0).click();
//
//            System.out.println("✅ Clicked Completed Ticket");
//
//            Thread.sleep(3000);
//
//            // Scroll inside completed ticket
//            try {
//                driver.findElement(
//                        AppiumBy.androidUIAutomator(
//                                "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"
//                        )
//                );
//            } catch (Exception ignored) {
//            }
//
//            Thread.sleep(2000);
//
//            // Back To List
//            wait.until(ExpectedConditions.elementToBeClickable(
//                    AppiumBy.accessibilityId("Back to List")
//            )).click();
//
//            System.out.println("✅ Clicked Back To List");
//
//            Thread.sleep(3000);
//
//            // Back Button
//            driver.executeScript(
//                    "mobile: clickGesture",
//                    java.util.Map.of(
//                            "x", 88,
//                            "y", 152
//                    )
//            );
//
//            System.out.println("✅ Clicked Back Button");
//
//            Thread.sleep(3000);

            driver.navigate().back();
            System.out.println("Navigated Back");

        }
        catch (Exception e) {

            System.out.println("Failed in Ticket History Flow");
            e.printStackTrace();
            throw e;
        }
    }
}