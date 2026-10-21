package com.AndroidTest.A3CollectorSupervisorCancelApprovalFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class DOrderHistoryPage extends BaseClassMobile {

    private final WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(40));

    //=========================================================
    // Locators
    //=========================================================

    // Order History
    private final By ORDER_HISTORY =
            AppiumBy.xpath(
                    "//android.widget.ImageView[" +
                            "contains(@content-desc,'Order History')" +
                            " and contains(@content-desc,'Cancel')" +
                            " and @clickable='true'" +
                            "]"
            );

    // Cancel Orders Tab
    private final By CANCEL_ORDERS_TAB =
            AppiumBy.xpath("//android.view.View[contains(@content-desc,'Cancel Orders') and contains(@content-desc,'Tab 2 of 3')]");


    // View Details
    private final By VIEW_DETAILS =
            AppiumBy.accessibilityId("View Details");

    // Close
    private final By CLOSE_BUTTON =
            AppiumBy.accessibilityId("Close");

    // Approval Status
    private final By APPROVED_STATUS =
            AppiumBy.xpath(
                    "(//android.widget.ScrollView/android.view.View[@content-desc='Approved'])[2]"
            );


    //=========================================================
    // Main Flow
    //=========================================================

    public void verifyCancelledOrderApproval() {

        //=====================================================
        // 1. Scroll Down
        //=====================================================

        scrollDown();

        //=====================================================
        // 2. Click Order History
        //=====================================================

        wait.until(ExpectedConditions.elementToBeClickable(ORDER_HISTORY)).click();

        ExtentTestListener.logStep("Order History clicked successfully");


        //=====================================================
        // Click Cancel Orders Tab
        //=====================================================

        WebElement cancelOrdersTab = wait.until(
                ExpectedConditions.presenceOfElementLocated(CANCEL_ORDERS_TAB)
        );

        wait.until(ExpectedConditions.elementToBeClickable(cancelOrdersTab));

        cancelOrdersTab.click();

        ExtentTestListener.logStep("Cancel Orders tab clicked successfully");



        //=====================================================
        // 4. Get Saved Order Number
        //=====================================================

        String orderNumber = utilities.COrderDataDoorPickup.orderNumberDoorPickup;

        if (orderNumber == null || orderNumber.trim().isEmpty()) {
            throw new RuntimeException("Saved Order Number is empty");
        }

        orderNumber = orderNumber.trim();

        ExtentTestListener.logStep("Searching Cancelled Order : " + orderNumber);


        //=====================================================
        // 5. Find Saved Order
        //=====================================================

        By savedOrderLocator =
                AppiumBy.xpath("//android.view.View[contains(@content-desc,'Order ID: "
                        + orderNumber
                        + "')]");

        WebElement savedOrder = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        savedOrderLocator
                )
        );

        ExtentTestListener.logStep(
                "Saved Order found : " + orderNumber
        );


        //=====================================================
        // 6. Verify Order Number in Cancel Orders
        //=====================================================

        String orderDetails =
                savedOrder.getAttribute("content-desc");

        if (!orderDetails.contains(orderNumber)) {

            throw new AssertionError(
                    "Order Number not found. Expected: "
                            + orderNumber
                            + " | Actual: "
                            + orderDetails
            );
        }

        ExtentTestListener.logStep(
                "Order Number verified : " + orderNumber
        );


        //=====================================================
        // 7. Click View Details
        //=====================================================

        WebElement viewDetailsButton =
                savedOrder.findElement(VIEW_DETAILS);

        viewDetailsButton.click();

        ExtentTestListener.logStep(
                "View Details clicked for Order : " + orderNumber
        );


        //=====================================================
        // 8. Verify Order Number in View Details
        //=====================================================

        By orderNumberLocator =
                AppiumBy.accessibilityId(orderNumber);

        WebElement orderNumberElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        orderNumberLocator
                )
        );

        String displayedOrderNumber =
                orderNumberElement.getAttribute("content-desc");

        if (!orderNumber.equals(displayedOrderNumber)) {

            throw new AssertionError(
                    "Order Number mismatch. Expected: "
                            + orderNumber
                            + " | Actual: "
                            + displayedOrderNumber
            );
        }

        ExtentTestListener.logStep(
                "Order Number verified in View Details : "
                        + displayedOrderNumber
        );


        //=====================================================
        // 9. Verify Approval Status
        //=====================================================

        verifyApprovalStatus();


        //=====================================================
        // 10. Click Close
        //=====================================================

        wait.until(
                ExpectedConditions.elementToBeClickable(CLOSE_BUTTON)
        ).click();
        driver.navigate().back();
        ExtentTestListener.logStep(
                "View Details closed successfully"
        );
    }


    //=========================================================
    // Verify Approval Status
    //=========================================================

    private void verifyApprovalStatus() {

        for (int i = 0; i < 6; i++) {

            try {

                WebElement approved =
                        driver.findElement(APPROVED_STATUS);

                if (approved.isDisplayed()) {

                    String status =
                            approved.getAttribute("content-desc");

                    if (!"Approved".equalsIgnoreCase(status)) {

                        throw new AssertionError(
                                "Approval Status is not Approved. Actual: "
                                        + status
                        );
                    }

                    ExtentTestListener.logStep(
                            "Approval Status verified : Approved"
                    );

                    return;
                }

            } catch (org.openqa.selenium.NoSuchElementException ignored) {
                // Continue scrolling
            }

            driver.executeScript(
                    "mobile: swipeGesture",
                    Map.of(
                            "left", 100,
                            "top", 500,
                            "width", 520,
                            "height", 900,
                            "direction", "up",
                            "percent", 0.70
                    )
            );
        }

        throw new RuntimeException(
                "Approval Status 'Approved' not found"
        );
    }
}
