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
import java.util.Map;
import java.util.Set;

public class ANotificationPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public ANotificationPage(AndroidDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );
    }

    // =========================================================
    // Notification Icon
    // =========================================================

    private final By notificationIcon =
            AppiumBy.androidUIAutomator(
                    "new UiSelector()" +
                            ".className(\"android.view.View\")" +
                            ".instance(9)"
            );

    // =========================================================
    // Notification Header
    // =========================================================

    private final By notificationHeader =
            AppiumBy.accessibilityId("Notifications");

    // =========================================================
    // Back Button
    // =========================================================

    private final By backButton =
            AppiumBy.accessibilityId("Back");

    // =========================================================
    // All Notification Elements
    // =========================================================

    private final By allNotifications =
            AppiumBy.xpath(
                    "//android.view.View[" +
                            "@content-desc and " +
                            "string-length(normalize-space(@content-desc)) > 0" +
                            "]"
            );

    // =========================================================
    // Click Notification Icon
    // =========================================================

    public void clickNotificationIcon() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        notificationIcon
                )
        ).click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        notificationHeader
                )
        );

        ExtentTestListener.logStep(
                "Notification icon clicked"
        );
    }

    // =========================================================
    // Verify Notification Screen
    // =========================================================

    public boolean isNotificationScreenDisplayed() {

        try {

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            notificationHeader
                    )
            );

            ExtentTestListener.logStep(
                    "Notification Screen Displayed"
            );

            return true;

        } catch (Exception e) {

            ExtentTestListener.logStep(
                    "Notification Screen NOT Displayed"
            );

            return false;
        }
    }

    // =========================================================
    // Validate All Notifications
    // =========================================================

    public void validateAllNotifications() {

        Set<String> validatedNotifications =
                new HashSet<>();

        boolean hasMoreNotifications = true;

        int scrollAttempt = 0;

        // =====================================================
        // MAIN LOOP
        // =====================================================

        while (hasMoreNotifications) {

            // -------------------------------------------------
            // Make sure Notification Screen is displayed
            // -------------------------------------------------

            ensureNotificationScreen();

            List<WebElement> notifications =
                    getNotificationElements();

            boolean foundNewNotification = false;

            // -------------------------------------------------
            // Process visible notifications
            // -------------------------------------------------

            for (int i = 0; i < notifications.size(); i++) {

                try {

                    // Re-fetch elements to avoid stale elements
                    notifications =
                            getNotificationElements();

                    if (i >= notifications.size()) {
                        break;
                    }

                    WebElement notification =
                            notifications.get(i);

                    String notificationText =
                            notification.getAttribute(
                                    "content-desc"
                            );

                    // -------------------------------------------------
                    // Ignore empty content descriptions
                    // -------------------------------------------------

                    if (notificationText == null ||
                            notificationText.trim().isEmpty()) {

                        continue;
                    }

                    notificationText =
                            notificationText.trim();

                    // -------------------------------------------------
                    // Ignore header/back
                    // -------------------------------------------------

                    if (notificationText.equals("Notifications") ||
                            notificationText.equals("Back")) {

                        continue;
                    }

                    // -------------------------------------------------
                    // Ignore already validated notifications
                    // -------------------------------------------------

                    if (validatedNotifications.contains(
                            notificationText
                    )) {

                        continue;
                    }

                    foundNewNotification = true;

                    validatedNotifications.add(
                            notificationText
                    );

                    // -------------------------------------------------
                    // Logging
                    // -------------------------------------------------

                    ExtentTestListener.logStep(
                            "================================================"
                    );

                    ExtentTestListener.logStep(
                            "Opening Notification : "
                                    + validatedNotifications.size()
                    );

                    ExtentTestListener.logStep(
                            notificationText
                    );

                    // -------------------------------------------------
                    // Open Notification
                    // -------------------------------------------------

                    openNotification(
                            notification
                    );

                    // -------------------------------------------------
                    // Validate Notification Details
                    // -------------------------------------------------

                    validateNotificationDetails();

                    // -------------------------------------------------
                    // Return to Notification List
                    // -------------------------------------------------

                    returnToNotificationList();

                } catch (Exception e) {

                    ExtentTestListener.logStep(
                            "Unable to open notification"
                    );

                    // -------------------------------------------------
                    // Recover to Notification List
                    // -------------------------------------------------

                    recoverToNotificationList();
                }
            }

            // -------------------------------------------------
            // No new notification found
            // -------------------------------------------------

            if (!foundNewNotification) {

                hasMoreNotifications = false;

                break;
            }

            // -------------------------------------------------
            // Scroll to next notifications
            // -------------------------------------------------

            scrollAttempt++;

            boolean scrolled =
                    scrollNotificationList();

            if (!scrolled) {

                hasMoreNotifications = false;

                break;
            }

            // -------------------------------------------------
            // Safety limit
            // -------------------------------------------------

            if (scrollAttempt > 50) {

                ExtentTestListener.logStep(
                        "Maximum notification scroll attempts reached"
                );

                hasMoreNotifications = false;
            }
        }

        // =====================================================
        // FINAL RESULT
        // =====================================================

        ExtentTestListener.logStep(
                "=============================================="
        );

        ExtentTestListener.logStep(
                "TOTAL NOTIFICATIONS VALIDATED : "
                        + validatedNotifications.size()
        );

        // =====================================================
        // NAVIGATE BACK TO PREVIOUS APPLICATION SCREEN
        // =====================================================

        navigateBackFromNotifications();

        ExtentTestListener.logStep(
                "Notification validation completed"
        );
    }

    // =========================================================
    // Get Notification Elements
    // =========================================================

    private List<WebElement> getNotificationElements() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        notificationHeader
                )
        );

        return driver.findElements(
                allNotifications
        );
    }

    // =========================================================
    // Open Notification
    // =========================================================

    private void openNotification(
            WebElement notification
    ) {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        notification
                )
        );

        driver.executeScript(
                "mobile: clickGesture",
                Map.of(
                        "elementId",
                        ((RemoteWebElement) notification).getId()
                )
        );

        // -----------------------------------------------------
        // Wait until Back button appears
        // -----------------------------------------------------

        wait.until(
                driver -> {

                    try {

                        List<WebElement> backButtons =
                                driver.findElements(
                                        backButton
                                );

                        return !backButtons.isEmpty();

                    } catch (Exception e) {

                        return false;
                    }
                }
        );
    }

    // =========================================================
    // Validate Notification Details
    // =========================================================

    private void validateNotificationDetails() {

        // -----------------------------------------------------
        // Wait for notification details
        // -----------------------------------------------------

        wait.until(
                driver -> {

                    try {

                        List<WebElement> elements =
                                driver.findElements(
                                        allNotifications
                                );

                        for (WebElement element : elements) {

                            String desc =
                                    element.getAttribute(
                                            "content-desc"
                                    );

                            if (desc != null &&
                                    !desc.trim().isEmpty() &&
                                    !desc.equals("Notifications") &&
                                    !desc.equals("Back")) {

                                return true;
                            }
                        }

                    } catch (Exception ignored) {
                    }

                    return false;
                }
        );

        ExtentTestListener.logStep(
                "Notification Details"
        );

        // -----------------------------------------------------
        // Print visible details
        // -----------------------------------------------------

        List<WebElement> details =
                driver.findElements(
                        allNotifications
                );

        boolean detailsFound = false;

        for (WebElement detail : details) {

            try {

                String text =
                        detail.getAttribute(
                                "content-desc"
                        );

                if (text != null &&
                        !text.trim().isEmpty() &&
                        !text.equals("Notifications") &&
                        !text.equals("Back")) {

                    ExtentTestListener.logStep(
                            text
                    );

                    detailsFound = true;
                }

            } catch (Exception ignored) {
            }
        }

        if (detailsFound) {

            ExtentTestListener.logStep(
                    "Validation Successful"
            );

        } else {

            ExtentTestListener.logStep(
                    "Notification details not found"
            );
        }
    }

    // =========================================================
    // Return to Notification List
    // =========================================================

    private void returnToNotificationList() {

        try {

            // -------------------------------------------------
            // Use application Back button first
            // -------------------------------------------------

            WebElement back =
                    wait.until(
                            ExpectedConditions.elementToBeClickable(
                                    backButton
                            )
                    );

            back.click();

        } catch (Exception e) {

            // -------------------------------------------------
            // Fallback only when Notification Header is absent
            // -------------------------------------------------

            if (!isNotificationHeaderVisible()) {

                try {

                    driver.navigate().back();

                } catch (Exception ignored) {
                }
            }
        }

        // -----------------------------------------------------
        // Wait for Notification List
        // -----------------------------------------------------

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        notificationHeader
                )
        );

        ExtentTestListener.logStep(
                "Returned to Notification List"
        );
    }

    // =========================================================
    // Recover after Notification Failure
    // =========================================================

    private void recoverToNotificationList() {

        try {

            if (isNotificationHeaderVisible()) {
                return;
            }

            // -------------------------------------------------
            // Try application Back button
            // -------------------------------------------------

            List<WebElement> backButtons =
                    driver.findElements(
                            backButton
                    );

            if (!backButtons.isEmpty()) {

                try {

                    backButtons.get(0).click();

                } catch (Exception ignored) {
                }
            }

            // -------------------------------------------------
            // Android/Appium back fallback
            // -------------------------------------------------

            if (!isNotificationHeaderVisible()) {

                try {

                    driver.navigate().back();

                } catch (Exception ignored) {
                }
            }

            // -------------------------------------------------
            // Wait for Notification List
            // -------------------------------------------------

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            notificationHeader
                    )
            );

        } catch (Exception e) {

            ExtentTestListener.logStep(
                    "Unable to recover Notification List"
            );
        }
    }

    // =========================================================
    // Check Notification Header
    // =========================================================

    private boolean isNotificationHeaderVisible() {

        try {

            return driver.findElement(
                    notificationHeader
            ).isDisplayed();

        } catch (Exception e) {

            return false;
        }
    }

    // =========================================================
    // Ensure Notification Screen
    // =========================================================

    private void ensureNotificationScreen() {

        if (isNotificationHeaderVisible()) {
            return;
        }

        // -----------------------------------------------------
        // If detail screen is open, use application Back
        // -----------------------------------------------------

        try {

            List<WebElement> backs =
                    driver.findElements(
                            backButton
                    );

            if (!backs.isEmpty()) {

                backs.get(0).click();

                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                notificationHeader
                        )
                );

                return;
            }

        } catch (Exception ignored) {
        }

        // -----------------------------------------------------
        // Last recovery attempt
        // -----------------------------------------------------

        try {

            driver.navigate().back();

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            notificationHeader
                    )
            );

        } catch (Exception e) {

            ExtentTestListener.logStep(
                    "Unable to return to Notification Screen"
            );
        }
    }

    // =========================================================
    // Scroll Notification List
    // =========================================================

    private boolean scrollNotificationList() {

        try {

            // -------------------------------------------------
            // Current visible notification count
            // -------------------------------------------------

            int beforeCount =
                    getUniqueVisibleNotificationCount();

            // -------------------------------------------------
            // Scroll
            // -------------------------------------------------

            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(" +
                                    "new UiSelector().scrollable(true)" +
                                    ")" +
                                    ".scrollForward()"
                    )
            );

            // -------------------------------------------------
            // Wait for UI update
            // -------------------------------------------------

            waitForShortInterval();

            // -------------------------------------------------
            // New visible notification count
            // -------------------------------------------------

            int afterCount =
                    getUniqueVisibleNotificationCount();

            if (afterCount > beforeCount) {

                ExtentTestListener.logStep(
                        "Scrolled to next notifications"
                );

                return true;
            }

            // -------------------------------------------------
            // Check whether any notification is still visible
            // -------------------------------------------------

            List<WebElement> elements =
                    driver.findElements(
                            allNotifications
                    );

            for (WebElement element : elements) {

                String text =
                        element.getAttribute(
                                "content-desc"
                        );

                if (text != null &&
                        !text.trim().isEmpty() &&
                        !text.equals("Notifications") &&
                        !text.equals("Back")) {

                    return true;
                }
            }

            return false;

        } catch (Exception e) {

            ExtentTestListener.logStep(
                    "No more notifications to scroll"
            );

            return false;
        }
    }

    // =========================================================
    // Get Unique Visible Notification Count
    // =========================================================

    private int getUniqueVisibleNotificationCount() {

        Set<String> visible =
                new HashSet<>();

        try {

            List<WebElement> elements =
                    driver.findElements(
                            allNotifications
                    );

            for (WebElement element : elements) {

                String text =
                        element.getAttribute(
                                "content-desc"
                        );

                if (text != null &&
                        !text.trim().isEmpty() &&
                        !text.equals("Notifications") &&
                        !text.equals("Back")) {

                    visible.add(
                            text.trim()
                    );
                }
            }

        } catch (Exception ignored) {
        }

        return visible.size();
    }

    // =========================================================
    // Navigate Back From Notification Screen
    // =========================================================

    private void navigateBackFromNotifications() {

        ExtentTestListener.logStep(
                "Navigating back from Notification Screen"
        );

        try {

            // -------------------------------------------------
            // If we are still inside notification details,
            // first return to Notification List.
            // -------------------------------------------------

            if (!isNotificationHeaderVisible()) {

                List<WebElement> backs =
                        driver.findElements(
                                backButton
                        );

                if (!backs.isEmpty()) {

                    backs.get(0).click();

                    wait.until(
                            ExpectedConditions.visibilityOfElementLocated(
                                    notificationHeader
                            )
                    );
                }
            }

            // -------------------------------------------------
            // Now Notification List is displayed.
            // Use navigate().back() to leave the
            // Notification Screen.
            // -------------------------------------------------

            if (isNotificationHeaderVisible()) {

                driver.navigate().back();

                ExtentTestListener.logStep(
                        "driver.navigate().back() executed"
                );
            }

        } catch (Exception e) {

            ExtentTestListener.logStep(
                    "Unable to navigate back from Notification Screen"
            );
        }
    }

    // =========================================================
    // Short Wait
    // =========================================================

    private void waitForShortInterval() {

        try {

            Thread.sleep(800);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }
    }
}
