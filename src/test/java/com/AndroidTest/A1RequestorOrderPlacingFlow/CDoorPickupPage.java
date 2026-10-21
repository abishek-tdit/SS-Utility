package com.AndroidTest.A1RequestorOrderPlacingFlow;

import java.time.Duration;
import java.util.Map;

import Base.ExtentTestListener;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class CDoorPickupPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    // =========================================================
    // LOCATORS
    // =========================================================

    // Request Now - Home Screen
    private final By doorstepPickup = AppiumBy.xpath(
            "//android.widget.ImageView[@content-desc='Doorstep Pickup\n" +
                    "We come to your place to collect your items']"
    );

    // Material Checkbox
    private final By materialCheckBox =
            AppiumBy.className("android.widget.CheckBox");

    // Continue
    private final By continueButton =
            AppiumBy.accessibilityId("Continue");


    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public CDoorPickupPage(AndroidDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(30)
        );
    }


    // =========================================================
    // MAIN FLOW
    // =========================================================

    public void selectDoorstepPickupFlow() {

        System.out.println("==============================================");
        System.out.println("Doorstep Pickup Flow Started");
        System.out.println("==============================================");


        // =====================================================
        // 1. SCROLL LITTLE DOWN
        // =====================================================

        scrollLittleDown();

        //2. DOORSTEP PICKUP
        WebElement doorstepPickupButton = wait.until(
                ExpectedConditions.elementToBeClickable(doorstepPickup)
        );

        doorstepPickupButton.click();

        ExtentTestListener.logStep(
                "Doorstep Pickup clicked successfully"
        );

        System.out.println("Doorstep Pickup clicked successfully");


        // =====================================================
        // 3. CLICK CHECKBOX
        // =====================================================

        WebElement checkbox = wait.until(
                ExpectedConditions.elementToBeClickable(
                        materialCheckBox
                )
        );

        checkbox.click();

        System.out.println("Checkbox Selected");


        // =====================================================
        // 4. CLICK CONTINUE
        // =====================================================

        WebElement continueBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        continueButton
                )
        );

        continueBtn.click();

        System.out.println("Continue clicked");


        System.out.println("==============================================");
        System.out.println("Doorstep Pickup Flow Completed");
        System.out.println("==============================================");
    }


    // =========================================================
    // SMALL SCROLL
    // =========================================================

    private void scrollLittleDown() {

        try {

            driver.executeScript(
                    "mobile: scrollGesture",
                    Map.of(
                            "left", 50,
                            "top", 300,
                            "width", 620,
                            "height", 900,
                            "direction", "down",
                            "percent", 0.35
                    )
            );

            System.out.println("Page scrolled slightly down");

        } catch (Exception ignored) {
            System.out.println("Small scroll skipped");
        }
    }
}
