package com.AndroidTest.H2CollectorSupervisorRescheduleApprovalFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class DOrderHistoryPage extends BaseClassMobile {

    public static void openCancelledOrderDetails() throws InterruptedException {

        // Scroll until Order History is visible
        ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", Map.of(
                "left", 500,
                "top", 1200,
                "width", 300,
                "height", 500,
                "direction", "up",
                "percent", 0.25));

        Thread.sleep(1000);

        // Wait for Order History
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement orderHistory = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId(
                                "Order History\nReassigning | Rescheduled | Cancel")));

        // Click
        orderHistory.click();

        ExtentTestListener.logStep("Order History clicked");

        // Swipe LEFT to bring Rescheduled tab into view
        // Swipe LEFT - 1
        driver.executeScript(
                "mobile: swipeGesture",
                Map.of(
                        "left", 100,
                        "top", 720,
                        "width", 520,
                        "height", 120,
                        "direction", "left",
                        "percent", 1.0
                ));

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
                        "percent", 1.0
                ));

        Thread.sleep(500);

//

        // ==============================
        // Click View Details
        // ==============================
        WebElement viewDetails = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("View Details")));

        viewDetails.click();
        ExtentTestListener.logStep("View Details clicked");

        Thread.sleep(3000);

        // ==============================
        // Slow Scroll Down
        // ==============================
        for (int i = 0; i < 3; i++) {

            driver.executeScript(
                    "mobile: swipeGesture",
                    java.util.Map.of(
                            "left", 100,
                            "top", 300,
                            "width", 500,
                            "height", 1000,
                            "direction", "up",
                            "percent", 0.8));

            Thread.sleep(2000);
        }
        driver.navigate().back();
        Thread.sleep(2000);
        driver.navigate().back();

        ExtentTestListener.logStep("Navigated back successfully");
    }
}