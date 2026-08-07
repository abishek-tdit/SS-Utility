package com.AndroidTest.DCollectorNotificationValidationFlow;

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

    // Notification Icon (Dynamic)
    By notificationIcon = By.xpath("//*[matches(@content-desc,'[0-9]+')]");

    // Notification Header
    By notificationHeader = AppiumBy.accessibilityId("Notifications");

    // All Notifications
    By allNotifications = AppiumBy.xpath(
            "//android.view.View[contains(@content-desc,'Dear')]");

    // Notification Details
    By notificationDetails = AppiumBy.xpath(
            "//android.view.View[contains(@content-desc,'Dear')]");

    // Back Button
    By backButton = AppiumBy.accessibilityId("Back");

    // Click Notification Icon
    public void clickNotificationIcon() {

        wait.until(ExpectedConditions.elementToBeClickable(notificationIcon)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(notificationHeader));

        ExtentTestListener.logStep("Notification icon clicked");
    }

    // Verify Notification Screen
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

    // Validate All Notifications
    public void validateAllNotifications() throws InterruptedException {

        Set<String> validatedNotifications = new HashSet<>();

        boolean hasMoreNotifications = true;

        while (hasMoreNotifications) {

            List<WebElement> notifications = wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(allNotifications));

            boolean foundNewNotification = false;

            for (int i = 0; i < notifications.size(); i++) {

                notifications = wait.until(
                        ExpectedConditions.visibilityOfAllElementsLocatedBy(allNotifications));

                if (i >= notifications.size()) {
                    break;
                }

                WebElement notification = notifications.get(i);

                String notificationText = notification.getAttribute("content-desc");

                if (notificationText == null || notificationText.trim().isEmpty()) {
                    continue;
                }

                if (validatedNotifications.contains(notificationText)) {
                    continue;
                }

                foundNewNotification = true;

                validatedNotifications.add(notificationText);

                ExtentTestListener.logStep("======================================");
                ExtentTestListener.logStep("Opening Notification : " + validatedNotifications.size());
                ExtentTestListener.logStep(notificationText);

                try {

                    wait.until(ExpectedConditions.elementToBeClickable(notification));

                    driver.executeScript(
                            "mobile: clickGesture",
                            java.util.Map.of(
                                    "elementId",
                                    ((RemoteWebElement) notification).getId()));

                    Thread.sleep(2000);

                    WebElement details = wait.until(
                            ExpectedConditions.visibilityOfElementLocated(notificationDetails));

                    ExtentTestListener.logStep("Notification Details:");
                    ExtentTestListener.logStep(details.getAttribute("content-desc"));
                    ExtentTestListener.logStep("Validation Successful");

                }
                catch (Exception e)
                {
                    ExtentTestListener.logStep("Unable to open notification");

                    try {
                        driver.navigate().back();
                    }
                    catch (Exception ignored) {
                    }
                    wait.until(ExpectedConditions.visibilityOfElementLocated(notificationHeader));
                    continue;
                }

                // Back to Notification List
                try {
                    wait.until(ExpectedConditions.elementToBeClickable(backButton)).click();
                }
                catch (Exception e)
                {
                    driver.navigate().back();
                }
                wait.until(ExpectedConditions.visibilityOfElementLocated(notificationHeader));

                Thread.sleep(1500);
            }

            // Scroll
            try {
                driver.findElement(
                        AppiumBy.androidUIAutomator(
                                "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"));

                Thread.sleep(2000);

            }
            catch (Exception e)
            {
                hasMoreNotifications = false;
            }

            if (!foundNewNotification) {

                hasMoreNotifications = false;
            }
        }
        ExtentTestListener.logStep("TOTAL NOTIFICATIONS VALIDATED : "
                + validatedNotifications.size());
    }

    // Back To Home
    public void goBackToHome() {

        try {

            driver.navigate().back();

            Thread.sleep(1500);

            if (!driver.findElements(notificationHeader).isEmpty()) {

                driver.navigate().back();

                Thread.sleep(1500);
            }

            ExtentTestListener.logStep("Returned to Home Screen");

        }
        catch (Exception e)
        {
            throw new RuntimeException("Unable to navigate back to Home Screen", e);
        }
    }
}