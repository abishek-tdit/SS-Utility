package com.AndroidTest.B3CollectorSupervisorRescheduleApprovalFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import utilities.DOrderDataReschedule;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class DOrderHistoryPage extends BaseClassMobile {

    public static void openCancelledOrderDetails() throws InterruptedException {


        // Wait for Order History
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        scrollDown();
        WebElement orderHistory = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId(
                                "Order History\nReassigning | Rescheduled | Cancel")));

        // Click
        orderHistory.click();

        ExtentTestListener.logStep("Order History clicked");

        // Swipe LEFT - 1
        driver.executeScript(
                "mobile: swipeGesture",
                Map.of(
                        "left", 100,
                        "top", 720,
                        "width", 520,
                        "height", 120,
                        "direction", "left",
                        "percent", 1.0));

        Thread.sleep(500);

        // Swipe LEFT - 2
        driver.executeScript(
                "mobile: swipeGesture",
                Map.of(
                        "left", 100,
                        "top", 720,
                        "width", 520,
                        "height", 120,
                        "direction", "left",
                        "percent", 1.0));

        Thread.sleep(500);


        // ============================================================
        // GET SAVED DOOR PICKUP ORDER NUMBER
        // ============================================================

        String orderNumber =
                DOrderDataReschedule.orderNumberReschedule;

        System.out.println(
                "Saved Reschedule Order : " + orderNumber
        );


        if (orderNumber == null || orderNumber.trim().isEmpty()) {

            throw new RuntimeException(
                    "Saved Reschedule order number is null or empty"
            );
        }


        // ============================================================
        // FIND SAVED ORDER
        // IF NOT VISIBLE -> SLOWLY SCROLL DOWN
        // ============================================================

        WebElement order = null;

        for (int i = 0; i < 10; i++) {

            try {

                System.out.println(
                        "Searching for Order : "
                                + orderNumber
                                + " | Attempt : "
                                + (i + 1)
                );

                order = driver.findElement(
                        AppiumBy.xpath(
                                "//*[contains(@text,'" + orderNumber + "') " +
                                        "or contains(@content-desc,'" + orderNumber + "')]"
                        )
                );


                if (order.isDisplayed()) {

                    System.out.println(
                            "Order found : " + orderNumber
                    );

                    ExtentTestListener.logStep(
                            "Order found : " + orderNumber
                    );

                    break;
                }

            } catch (Exception e) {

                order = null;

                System.out.println(
                        "Order not visible. Scrolling down..."
                );
            }


            // ========================================================
            // SLOW SCROLL DOWN
            // ========================================================

            driver.executeScript(
                    "mobile: swipeGesture",
                    Map.of(
                            "left", 100,
                            "top", 400,
                            "width", 520,
                            "height", 900,
                            "direction", "up",
                            "percent", 0.35
                    )
            );

            Thread.sleep(1000);
        }


        // ============================================================
        // CHECK WHETHER ORDER WAS FOUND
        // ============================================================

        if (order == null) {

            throw new RuntimeException(
                    "Saved order not found after scrolling : "
                            + orderNumber
            );
        }


        // ============================================================
        // CLICK VIEW DETAILS FOR THE SAME ORDER
        // ============================================================

        WebElement viewDetails = null;

        try {

            viewDetails = order.findElement(
                    AppiumBy.xpath(
                            "./ancestor::*[.//*[contains(@text,'"
                                    + orderNumber
                                    + "') or contains(@content-desc,'"
                                    + orderNumber
                                    + "')]][1]"
                                    + "//*[contains(@content-desc,'View Details')]"
                    )
            );

        } catch (Exception e) {

            System.out.println("Could not find View Details inside order card.");

            System.out.println("Trying fallback View Details locator...");

            viewDetails = driver.findElement(
                    AppiumBy.accessibilityId("View Details"));
        }


        // ============================================================
        // CLICK VIEW DETAILS
        // ============================================================

        wait.until(
                ExpectedConditions.visibilityOf(viewDetails)
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(viewDetails)
        );

        viewDetails.click();

        ExtentTestListener.logStep(
                "View Details clicked for Order : "
                        + orderNumber
        );


        // ============================================================
        // WAIT FOR ORDER DETAILS PAGE
        // ============================================================

        Thread.sleep(2000);


        // ============================================================
        // SLOW SCROLL DOWN ON DETAILS PAGE
        // ============================================================

        for (int i = 0; i < 3; i++) {

            driver.executeScript(
                    "mobile: swipeGesture",
                    Map.of(
                            "left", 100,
                            "top", 300,
                            "width", 500,
                            "height", 1000,
                            "direction", "up",
                            "percent", 0.50
                    )
            );

            Thread.sleep(1000);
        }

//        // ==============================
//        // Click View Details
//        // ==============================
//        WebElement viewDetails = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        AppiumBy.accessibilityId("View Details")));
//
//        viewDetails.click();
//        ExtentTestListener.logStep("View Details clicked");
//
//        Thread.sleep(3000);
//
//        // ==============================
//        // Slow Scroll Down
//        // ==============================
//        for (int i = 0; i < 3; i++) {
//
//            driver.executeScript(
//                    "mobile: swipeGesture",
//                    java.util.Map.of(
//                            "left", 100,
//                            "top", 300,
//                            "width", 500,
//                            "height", 1000,
//                            "direction", "up",
//                            "percent", 0.8));
//
//            Thread.sleep(2000);
//        }
        driver.navigate().back();
        Thread.sleep(2000);
        driver.navigate().back();

        ExtentTestListener.logStep("Navigated back successfully");
    }
}