package com.AndroidTest.MCollectorSupervisorNotificationValidationFlow;

import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BNotificationPage {

    AndroidDriver driver;
    WebDriverWait wait;

    public BNotificationPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Notification Icon
    By notificationIcon =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().className(\"android.view.View\").instance(9)");

    // Notification Header
    By notificationHeader = AppiumBy.accessibilityId("Notifications");

    // All Notifications
    By allNotifications = AppiumBy.xpath(
            "//android.view.View[contains(@content-desc,'Cancellation Raised')]");

    // Notification Details
    By notificationDetails = AppiumBy.xpath(
            "//android.view.View[contains(@content-desc,'Cancellation Raised')]");

    // Back Button
    By backButton = AppiumBy.accessibilityId("Back");


    // CLICK NOTIFICATION ICON
    public void clickNotificationIcon() {

        WebElement icon = wait.until(
                ExpectedConditions.presenceOfElementLocated(notificationIcon));

        driver.executeScript(
                "mobile: clickGesture",
                java.util.Map.of(
                        "elementId",
                        ((RemoteWebElement) icon).getId()));

        ExtentTestListener.logStep("✅ Notification icon clicked");
    }

    // CHECK NOTIFICATION SCREEN
    public boolean isNotificationScreenDisplayed() {

        try {

            wait.until(ExpectedConditions.visibilityOfElementLocated(notificationHeader));

            ExtentTestListener.logStep("Notification Screen Displayed");
            return true;

        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("Notification Screen NOT Displayed");
            return false;
        }
    }

    // VALIDATE ALL NOTIFICATIONS
    public void validateAllNotifications() throws InterruptedException {

        Set<String> validatedNotifications = new HashSet<>();
        boolean hasMore = true;
        while (hasMore)
        {

            List<WebElement> notifications = driver.findElements(allNotifications);

            if (notifications.isEmpty()) {
                ExtentTestListener.logStep("No more notifications found.");
                break;
            }

            boolean foundNewNotification = false;
            for (int i = 0; i < notifications.size(); i++) {
                notifications = driver.findElements(allNotifications);

                if (notifications.isEmpty()) {
                    break;
                }
                if (i >= notifications.size()) { break;
                }
                WebElement notification = notifications.get(i);
                String notificationText = notification.getAttribute("content-desc");
                if (validatedNotifications.contains(notificationText)) {continue;
                }

                foundNewNotification = true;
                validatedNotifications.add(notificationText);

                ExtentTestListener.logStep("Opening Notification : " + validatedNotifications.size());
                ExtentTestListener.logStep(notificationText);

                try {
                    wait.until(ExpectedConditions.elementToBeClickable(notification));
                    driver.executeScript(
                            "mobile: clickGesture",
                            java.util.Map.of(
                                    "elementId",
                                    ((RemoteWebElement) notification).getId()));

                    Thread.sleep(1500);

                    WebElement details =
                            wait.until(ExpectedConditions.visibilityOfElementLocated(notificationDetails));
                    ExtentTestListener.logStep("Notification Details:");
                    ExtentTestListener.logStep(details.getAttribute("content-desc"));
                    ExtentTestListener.logStep("Validation Successful");
                }
                catch (Exception e)
                {
                    ExtentTestListener.logStep("Unable to open notification.");
                    ExtentTestListener.logStep(e.getMessage());

                    try {
                        driver.navigate().back();
                    }
                    catch (Exception ignored) {
                    }

                    wait.until(ExpectedConditions.visibilityOfElementLocated(notificationHeader));
                    continue;
                }

                // Back
                wait.until(ExpectedConditions.elementToBeClickable(backButton)).click();
                wait.until(ExpectedConditions.visibilityOfElementLocated(notificationHeader));
                Thread.sleep(1000);
            }

            // Scroll
            try {
                driver.findElement(
                        AppiumBy.androidUIAutomator(
                                "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"));
                Thread.sleep(1500);

            }
            catch (Exception e)
            {
                hasMore = false;
            }
            if (!foundNewNotification) {
                hasMore = false;
            }
        }
        ExtentTestListener.logStep("TOTAL NOTIFICATIONS VALIDATED : "
                + validatedNotifications.size());
    }
}