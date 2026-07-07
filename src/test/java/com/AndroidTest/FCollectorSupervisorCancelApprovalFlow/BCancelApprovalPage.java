package com.AndroidTest.FCollectorSupervisorCancelApprovalFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BCancelApprovalPage extends BaseClassMobile {

    public void openCancelledOrders() throws Exception {

        // Click Request Orders
        WebElement requestOrders = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Request Orders")
                )
        );

        requestOrders.click();

        System.out.println("Request Orders clicked");

        Thread.sleep(2000);

        // Swipe Left 3 times
        for (int i = 0; i < 3; i++) {

            driver.executeScript(
                    "mobile: swipeGesture",
                    java.util.Map.of(
                            "left", 100,
                            "top", 250,       // tab area
                            "width", 500,
                            "height", 150,
                            "direction", "left",
                            "percent", 0.95
                    )
            );

            System.out.println("Tab Swipe Left : " + (i + 1));

            Thread.sleep(1500);
        }

        // Click Canceled Tab
        WebElement cancelledTab = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath(
                                "//android.view.View[contains(@content-desc,'Cancelled')]"
                        )
                )
        );

        cancelledTab.click();

        System.out.println("Cancelled Tab clicked");
        Thread.sleep(3000);

        // Click Approve Cancel
        boolean approveFound = false;

        for (int i = 0; i < 8; i++) {

            try {

                WebElement approveCancel = driver.findElement(
                        AppiumBy.accessibilityId("Approve Cancel")
                );

                if (approveCancel.isDisplayed()) {

                    approveCancel.click();

                    System.out.println("Approve Cancel clicked");

                    approveFound = true;
                    break;
                }

            } catch (Exception ignored) {
            }

            // Scroll Down
            Dimension size = driver.manage().window().getSize();

            int startX = size.width / 2;
            int startY = (int) (size.height * 0.80);
            int endY = (int) (size.height * 0.30);

            driver.executeScript(
                    "mobile: swipeGesture",
                    java.util.Map.of(
                            "left", startX - 50,
                            "top", endY,
                            "width", 100,
                            "height", startY - endY,
                            "direction", "up",
                            "percent", 1.0
                    )
            );

            System.out.println("Scrolling Down : " + (i + 1));

            Thread.sleep(1500);
        }

        if (!approveFound) {
            throw new RuntimeException("Approve Cancel button not found after scrolling");
        }

        Thread.sleep(2000);

        // Select Reason
        WebElement reason = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Unable to reach the requestor")
                )
        );

        reason.click();

        System.out.println("Cancellation Reason Selected");

        Thread.sleep(2000);

        // Click Submit
        WebElement submitBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Submit")
                )
        );

        submitBtn.click();

        System.out.println("Submit clicked");

        Thread.sleep(3000);

        // Click OK Popup
        WebElement okBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("OK")
                )
        );

        okBtn.click();

        System.out.println("OK Popup clicked");
        Thread.sleep(3000);
    }
}