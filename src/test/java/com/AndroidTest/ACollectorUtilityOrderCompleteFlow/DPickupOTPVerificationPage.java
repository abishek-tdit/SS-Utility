package com.AndroidTest.ACollectorUtilityOrderCompleteFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class DPickupOTPVerificationPage extends BaseClassMobile {

    public void verifyPickup() throws Exception {

        // Proceed with PIN
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement proceedBtn =
                wait.until(ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Proceed with PIN")));

        proceedBtn.click();
        //30sec for pin enter
        Thread.sleep(30000);

        //verify
        WebElement verifyBtn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.accessibilityId("Verify")
                )
        );

// Small wait for animation to complete
        Thread.sleep(1000);

// Try normal click first
        try {
            verifyBtn.click();
        } catch (Exception e) {

            System.out.println("Normal click failed. Trying clickGesture...");

            // Refresh the element
            verifyBtn = driver.findElement(AppiumBy.accessibilityId("Verify"));

            // Appium native click
            verifyBtn = driver.findElement(AppiumBy.accessibilityId("Verify"));
            verifyBtn.click();
        }

        System.out.println("Verify button clicked");

        //proceed popup
        ((JavascriptExecutor) driver).executeScript(
                "mobile: clickGesture",
                Map.of(
                        "x", 360,
                        "y", 995));

        System.out.println("Proceed clicked");
        Thread.sleep(5000);

        // Wait for popup
        WebElement popup = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        AppiumBy.xpath("//android.view.View[contains(@content-desc,'Status updated successfully')]")));

        System.out.println("Popup detected");


        Rectangle rect = popup.getRect();

        int centerX = rect.getX() + rect.getWidth() / 2;
        int startY = rect.getY();

        // Scan multiple Y positions (CRITICAL FIX)
        int[] yOffsets = {
                (int) (rect.getHeight() * 0.60),
                (int) (rect.getHeight() * 0.65),
                (int) (rect.getHeight() * 0.70),
                (int) (rect.getHeight() * 0.75)
        };

        boolean clicked = false;

        for (int offset : yOffsets) {
            int tapY = startY + offset;

            System.out.println("Trying tap at: " + centerX + ", " + tapY);

            ((JavascriptExecutor) driver).executeScript(
                    "mobile: clickGesture",
                    Map.of("x", centerX, "y", tapY)
            );

            Thread.sleep(1500);

            // CHECK IF POPUP CLOSED
            if (driver.findElements(
                    AppiumBy.xpath("//android.view.View[contains(@content-desc,'Status updated successfully')]")
            ).isEmpty()) {
                System.out.println("Successfully clicked Return to Dashboard");
                clicked = true;
                break;
            }
        }

        if (!clicked) {
            throw new RuntimeException("Could not click Return to Dashboard button");
        }
    }
}