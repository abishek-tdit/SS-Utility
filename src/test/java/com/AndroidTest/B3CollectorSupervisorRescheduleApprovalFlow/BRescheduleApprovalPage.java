package com.AndroidTest.B3CollectorSupervisorRescheduleApprovalFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import utilities.DOrderDataReschedule;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class BRescheduleApprovalPage extends BaseClassMobile {

    public void openRescheduleOrders() throws Exception {

        // =========================================================
        // CLICK REQUEST ORDERS
        // =========================================================

        WebElement requestOrders = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Request Orders")));

        requestOrders.click();

        ExtentTestListener.logStep("Request Orders clicked");

        // =========================================================
        // CLICK RESCHEDULE TAB
        // =========================================================

        WebElement rescheduleTab = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath(
                                "//android.view.View[contains(@content-desc,'Reschedule')]")));

        rescheduleTab.click();

        ExtentTestListener.logStep("Reschedule Tab clicked");

        // =========================================================
        // SCROLL DOWN
        // =========================================================

        driver.executeScript(
                "mobile: scrollGesture",
                Map.of(
                        "left", 100,
                        "top", 300,
                        "width", 500,
                        "height", 1000,
                        "direction", "down",
                        "percent", 0.35
                )
        );

        ExtentTestListener.logStep("Scrolled down");

        // =========================================================
        // GET ORDER NUMBER
        // =========================================================

        String orderNumber =
                DOrderDataReschedule.orderNumberReschedule;

        // =========================================================
        // CLICK CONFIRM FOR ORDER
        // =========================================================

        By confirmLocator = AppiumBy.xpath(
                "//android.view.View[contains(@content-desc,'"
                        + orderNumber
                        + "')]//android.view.View[@content-desc='Confirm']"
        );

        WebElement confirmBtn = wait.until(
                ExpectedConditions.elementToBeClickable(confirmLocator));

        confirmBtn.click();

        ExtentTestListener.logStep(
                "Confirm clicked for Order : " + orderNumber);

        // =========================================================
        // SELECT COLLECTOR
        // =========================================================

        By collectorBtn =
                AppiumBy.xpath(
                        "//android.widget.Button[@content-desc='Select Collector']");

        WebElement selectCollector = wait.until(
                ExpectedConditions.elementToBeClickable(collectorBtn));

        selectCollector.click();

        ExtentTestListener.logStep("Select Collector Clicked");

        // =========================================================
        // SELECT COLLECTOR - RAHUU
        // =========================================================

        WebElement collector = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Rahuu")));

        collector.click();

        ExtentTestListener.logStep(
                "Collector selected : Rahuu");

        // Wait for collector dropdown to disappear
        try {
            wait.until(ExpectedConditions.invisibilityOf(collector));
        } catch (Exception ignored) {
            // Dropdown may already be closed
        }

        // =========================================================
        // CLICK SELECT DATE
        // =========================================================

        WebElement selectDate = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath(
                                "(//android.view.View[@content-desc='Select Date'])[2]")));

        selectDate.click();

        ExtentTestListener.logStep(
                "Select Date dropdown clicked");

        // =========================================================
        // CALCULATE TOMORROW'S DATE
        // =========================================================

        LocalDate tomorrow = LocalDate.now().plusDays(1);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "d, EEEE, MMMM d, yyyy",
                        Locale.ENGLISH);

        String tomorrowDesc =
                tomorrow.format(formatter);

        DOrderDataReschedule.scheduleDate =
                tomorrowDesc;

        ExtentTestListener.logStep(
                "Selecting Date : " + tomorrowDesc);

        // =========================================================
        // SELECT TOMORROW'S DATE
        // =========================================================

        WebElement nextDay = findAndClickCalendarDate(tomorrowDesc);

        if (nextDay == null) {

            ExtentTestListener.logStep(
                    "Date not found in calendar : " + tomorrowDesc);

            throw new TimeoutException(
                    "Unable to find calendar date : " + tomorrowDesc);
        }

        ExtentTestListener.logStep(
                "Date selected successfully : " + tomorrowDesc);

        // Small wait for calendar selection to update
        waitForShortDuration(500);

        // =========================================================
        // CLICK OK
        // =========================================================

        WebElement okBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("OK")));

        okBtn.click();

        ExtentTestListener.logStep(
                "OK button clicked");

        // =========================================================
        // WAIT FOR CALENDAR TO CLOSE
        // =========================================================

        try {
            wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(
                            AppiumBy.accessibilityId("OK")));
        } catch (Exception ignored) {
            // Popup may already be closed
        }

        // =========================================================
        // SELECT FIRST AVAILABLE TIME SLOT
        // =========================================================

        List<WebElement> timeSlots = driver.findElements(
                AppiumBy.xpath(
                        "//android.view.View[" +
                                "starts-with(@content-desc,'Slot ') " +
                                "and @clickable='true' " +
                                "and @enabled='true'" +
                                "]"
                )
        );

        if (!timeSlots.isEmpty()) {

            WebElement firstSlot = timeSlots.get(0);

            String slotName =
                    firstSlot.getAttribute("content-desc");

            DOrderDataReschedule.scheduleTime =
                    slotName;

            firstSlot.click();

            ExtentTestListener.logStep(
                    "Selected First Available Time Slot : "
                            + DOrderDataReschedule.scheduleTime);

        } else {

            ExtentTestListener.logStep(
                    "No Available Time Slot Found");
        }

        // =========================================================
        // SCROLL TO REASON SECTION
        // =========================================================

        driver.executeScript(
                "mobile: scrollGesture",
                Map.of(
                        "left", 100,
                        "top", 800,
                        "width", 500,
                        "height", 600,
                        "direction", "down",
                        "percent", 0.8
                )
        );

        ExtentTestListener.logStep(
                "Scrolled down to Reason section");

        // =========================================================
        // SELECT REASON
        // =========================================================

        WebElement selectReason = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Select Reason")));

        selectReason.click();

        ExtentTestListener.logStep(
                "Select Reason dropdown clicked");

        // =========================================================
        // SELECT ASSIGN TO ANOTHER COLLECTOR
        // =========================================================

        WebElement reason = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId(
                                "Assign to another Collector")));

        reason.click();

        ExtentTestListener.logStep(
                "Reason selected : Assign to another Collector");

        // Wait for dropdown to close
        try {
            wait.until(
                    ExpectedConditions.invisibilityOf(reason));
        } catch (Exception ignored) {
            // Dropdown may already be closed
        }

        // =========================================================
        // LOG SAVED DATA
        // =========================================================

        ExtentTestListener.logStep(
                "SAVED RESCHEDULE DATA -> Order: "
                        + DOrderDataReschedule.orderNumberReschedule
                        + " | Date: "
                        + DOrderDataReschedule.scheduleDate
                        + " | Time: "
                        + DOrderDataReschedule.scheduleTime);

        // =========================================================
        // CLICK CONFIRM RESCHEDULE
        // =========================================================

        WebElement confirmReschedule = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId(
                                "Confirm Reschedule")));

        confirmReschedule.click();

        ExtentTestListener.logStep(
                "Confirm Reschedule clicked");

        // =========================================================
        // FINAL OK POPUP
        // =========================================================

        WebElement finalOkBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("OK")));

        finalOkBtn.click();

        ExtentTestListener.logStep(
                "Reschedule completed successfully - OK popup clicked");
    }


    // =============================================================
    // FIND AND CLICK CALENDAR DATE
    // =============================================================

    private WebElement findAndClickCalendarDate(String dateText) {

        // ---------------------------------------------------------
        // METHOD 1
        // descriptionContains
        //
        // Handles content-desc such as:
        //
        // "1, Thursday, October 1, 2026"
        //
        // or
        //
        // "1, Thursday, October 1, 2026\nSelected"
        // ---------------------------------------------------------

        try {

            By dateContainsLocator =
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().descriptionContains(\""
                                    + escapeForUiAutomator(dateText)
                                    + "\")"
                    );

            List<WebElement> dates =
                    driver.findElements(dateContainsLocator);

            for (WebElement date : dates) {

                try {

                    if (date.isDisplayed()
                            && date.isEnabled()) {

                        String contentDesc =
                                date.getAttribute("content-desc");

                        ExtentTestListener.logStep(
                                "Calendar date found : "
                                        + contentDesc);

                        // If element itself is clickable
                        if ("true".equals(
                                date.getAttribute("clickable"))) {

                            date.click();

                            return date;
                        }

                        // Otherwise try clicking the element
                        // directly
                        date.click();

                        return date;

                    }

                } catch (Exception ignored) {
                }
            }

        } catch (Exception ignored) {
        }

        // ---------------------------------------------------------
        // METHOD 2
        // XPath contains content-desc
        // ---------------------------------------------------------

        try {

            By xpathLocator =
                    AppiumBy.xpath(
                            "//*[contains(@content-desc,'"
                                    + dateText
                                    + "')]"
                    );

            List<WebElement> dates =
                    driver.findElements(xpathLocator);

            for (WebElement date : dates) {

                try {

                    if (!date.isDisplayed()) {
                        continue;
                    }

                    String contentDesc =
                            date.getAttribute("content-desc");

                    ExtentTestListener.logStep(
                            "Calendar XPath date found : "
                                    + contentDesc);

                    // Direct click
                    try {

                        date.click();

                        return date;

                    } catch (Exception ignored) {
                    }

                    // -------------------------------------------------
                    // METHOD 3
                    // Click clickable parent
                    // -------------------------------------------------

                    WebElement clickableParent =
                            date.findElement(
                                    AppiumBy.xpath(
                                            "./ancestor::*[@clickable='true'][1]"
                                    )
                            );

                    if (clickableParent.isDisplayed()
                            && clickableParent.isEnabled()) {

                        clickableParent.click();

                        return clickableParent;
                    }

                } catch (Exception ignored) {
                }
            }

        } catch (Exception ignored) {
        }

        // ---------------------------------------------------------
        // METHOD 4
        // Find text and click clickable ancestor
        // ---------------------------------------------------------

        try {

            By textLocator =
                    AppiumBy.xpath(
                            "//*[contains(@text,'"
                                    + dateText
                                    + "') "
                                    + "or contains(@content-desc,'"
                                    + dateText
                                    + "')]"
                    );

            List<WebElement> elements =
                    driver.findElements(textLocator);

            for (WebElement element : elements) {

                try {

                    if (!element.isDisplayed()) {
                        continue;
                    }

                    try {

                        element.click();

                        return element;

                    } catch (Exception ignored) {
                    }

                    WebElement parent =
                            element.findElement(
                                    AppiumBy.xpath(
                                            "./ancestor::*[@clickable='true'][1]"
                                    )
                            );

                    parent.click();

                    return parent;

                } catch (Exception ignored) {
                }
            }

        } catch (Exception ignored) {
        }

        return null;
    }


    // =============================================================
    // ESCAPE STRING FOR UIAUTOMATOR
    // =============================================================

    private String escapeForUiAutomator(String text) {

        return text
                .replace("\\", "\\\\")
                .replace("\"", "\\\"");
    }


    // =============================================================
    // SHORT WAIT
    // =============================================================

    private void waitForShortDuration(long milliseconds) {

        try {

            Thread.sleep(milliseconds);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }
    }
}