package com.AndroidTest.B3CollectorSupervisorRescheduleApprovalFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import Utility.BOrderDataReschedule;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class BRescheduleApprovalPage extends BaseClassMobile {

    public void openRescheduleOrders() throws Exception {

        // Click Request Orders
        WebElement requestOrders = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Request Orders")));

        requestOrders.click();

        ExtentTestListener.logStep("Request Orders clicked");

        Thread.sleep(2000);

        // Click Reschedule Tab
        WebElement rescheduleTab = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.view.View[contains(@content-desc,'Reschedule')]")));

        rescheduleTab.click();

        ExtentTestListener.logStep("Reschedule Tab clicked");

        Thread.sleep(2000);

        // Scroll down a little
        driver.executeScript(
                "mobile: scrollGesture",
                java.util.Map.of(
                        "left", 100,
                        "top", 300,
                        "width", 800,
                        "height", 1000,
                        "direction", "down",
                        "percent", 0.35
                )
        );

        ExtentTestListener.logStep("Scrolled down");

        Thread.sleep(1500);

        // Click Confirm for the created order
        String orderNumber = BOrderDataReschedule.orderNumberReschedule;

        By confirmLocator = AppiumBy.xpath(
                "//android.view.View[contains(@content-desc,'" + orderNumber + "')]//android.view.View[@content-desc='Confirm']"
        );

        WebElement confirmBtn = wait.until(
                ExpectedConditions.elementToBeClickable(confirmLocator));

        confirmBtn.click();

        ExtentTestListener.logStep("Confirm clicked for Order : " + orderNumber);


        // Click Select Collector dropdown
        By collectorBtn = AppiumBy.xpath("//android.widget.Button[@content-desc='Select Collector']");

        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.visibilityOfElementLocated(collectorBtn));

        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.elementToBeClickable(collectorBtn));

        driver.findElement(collectorBtn).click();

        ExtentTestListener.logStep("Select Collector Clicked");

        // Select Collector - Rahul
        WebElement collector = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Rahul")));

        collector.click();

        ExtentTestListener.logStep("Collector selected : Rahul");

        // Wait until the dropdown disappears before proceeding
        wait.until(ExpectedConditions.invisibilityOf(collector));

        // Click Select Date dropdown
        WebElement selectDate = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("(//android.view.View[@content-desc='Select Date'])[2]")));

        selectDate.click();

        ExtentTestListener.logStep("Select Date dropdown clicked");

        // Tomorrow's date
        LocalDate tomorrow = LocalDate.now().plusDays(1);

        // Format:
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("d, EEEE, MMMM d, yyyy", Locale.ENGLISH);

        String tomorrowDesc = tomorrow.format(formatter);

        ExtentTestListener.logStep("Selecting Date : " + tomorrowDesc);

        WebElement nextDay = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId(tomorrowDesc)));

        nextDay.click();
        ExtentTestListener.logStep("Next day date selected");
        Thread.sleep(500);

        // Wait until OK button becomes clickable
        WebElement okBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("OK")));

        okBtn.click();

        ExtentTestListener.logStep("OK button clicked");

        // Wait until calendar closes
        wait.until(ExpectedConditions.invisibilityOf(okBtn));

        //slot
        List<WebElement> timeSlots = driver.findElements(
                AppiumBy.xpath(
                        "//android.view.View[@content-desc='Scheduled Slot']/following-sibling::android.view.View[1]//android.view.View[@clickable='true']"
                )
        );

        if (!timeSlots.isEmpty()) {
            WebElement firstSlot = timeSlots.get(0);

            String time = firstSlot.getAttribute("content-desc");

            firstSlot.click();

            ExtentTestListener.logStep("Selected Time Slot : " + time);
        }

        // Scroll down to Reason section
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

        ExtentTestListener.logStep("Scrolled down to Reason section");

        // Click Select Reason dropdown
        WebElement selectReason = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Select Reason")));

        selectReason.click();

        ExtentTestListener.logStep("Select Reason dropdown clicked");

        // Select Reason - Assign to another Collector
        WebElement reason = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Assign to another Collector")));

        reason.click();

        ExtentTestListener.logStep("Reason selected : Assign to another Collector");

        // Wait for dropdown to close
        wait.until(ExpectedConditions.invisibilityOf(reason));

        // Click Confirm Reschedule
        WebElement confirmReschedule = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Confirm Reschedule")));

        confirmReschedule.click();

        ExtentTestListener.logStep("Confirm Reschedule clicked");

        // Wait for OK popup
        WebElement finalOkBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("OK")));

        finalOkBtn.click();

        ExtentTestListener.logStep("Reschedule completed successfully - OK popup clicked");

    }
}