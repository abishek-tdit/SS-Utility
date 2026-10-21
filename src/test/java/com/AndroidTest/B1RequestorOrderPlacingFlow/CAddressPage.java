package com.AndroidTest.B1RequestorOrderPlacingFlow;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CAddressPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    // =========================================================
    // LOCATORS
    // =========================================================

    private final By EDIT_ICON = AppiumBy.xpath(
            "//android.view.View[contains(@content-desc,'Current Location') " +
                    "and contains(@content-desc,'Ambattur Industrial Estate')]" +
                    "/android.view.View"
    );

    // =========================================================
    // SAVED ADDRESS DROPDOWN
    // =========================================================

    private final By SAVED_ADDRESS_DROPDOWN =
            AppiumBy.accessibilityId(
                    "Select location from saved addresses"
            );

    // =========================================================
    // SAVED ADDRESS
    // =========================================================

    private final By SAVED_ADDRESS = AppiumBy.xpath(
            "//android.view.View[" +
                    "normalize-space(@content-desc)=" +
                    "\"حي, Buqayq, 33262, Saudi Arabia\"" +
                    "]"
    );

    // =========================================================
    // OK POPUP
    // =========================================================

    private final By OK_BUTTON =
            AppiumBy.accessibilityId("OK");

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public CAddressPage(AndroidDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );
    }

    // =========================================================
    // EDIT ICON
    // =========================================================

    public void clickEditIcon() {

        System.out.println(
                "Waiting for Current Location edit icon..."
        );

        WebElement editIcon = wait.until(
                ExpectedConditions.elementToBeClickable(
                        EDIT_ICON
                )
        );

        System.out.println(
                "Current Location edit icon found"
        );

        editIcon.click();

        System.out.println(
                "PASS : Current Location edit icon clicked"
        );
    }

    // =========================================================
    // SAVED ADDRESS DROPDOWN
    // =========================================================

    public void clickSavedAddressDropdown() {

        System.out.println(
                "Waiting for saved address dropdown..."
        );

        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                        SAVED_ADDRESS_DROPDOWN
                )
        );

        System.out.println(
                "Saved address dropdown found"
        );

        dropdown.click();

        System.out.println(
                "PASS : Select location from saved addresses clicked"
        );
    }

    // =========================================================
    // SELECT SAVED ADDRESS
    // =========================================================

    public void selectSavedAddress() {

        System.out.println(
                "Waiting for Buqayq saved address..."
        );

        WebElement savedAddress = wait.until(
                ExpectedConditions.elementToBeClickable(
                        SAVED_ADDRESS
                )
        );

        System.out.println(
                "Buqayq saved address found"
        );

        savedAddress.click();

        System.out.println(
                "PASS : Saved address selected - " +
                        "حي, Buqayq, 33262, Saudi Arabia"
        );
    }

    // =========================================================
    // CLICK OK
    // =========================================================

    public void clickOkPopup() {

        System.out.println(
                "Waiting for OK popup..."
        );

        WebElement okButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        OK_BUTTON
                )
        );

        System.out.println(
                "OK popup found"
        );

        okButton.click();

        System.out.println(
                "PASS : OK button clicked"
        );
    }

    // =========================================================
    // COMPLETE ADDRESS UPDATE FLOW
    // =========================================================

    public void updateAddressFromSavedAddress() {

        System.out.println(
                "========== ADDRESS UPDATE STARTED =========="
        );

        // STEP 1 : CLICK EDIT ICON
        clickEditIcon();

        // STEP 2 : OPEN SAVED ADDRESS DROPDOWN
        clickSavedAddressDropdown();

        // STEP 3 : SELECT BUQAIQ ADDRESS
        selectSavedAddress();

        // STEP 4 : CLICK OK
        clickOkPopup();

        System.out.println(
                "========== ADDRESS UPDATE COMPLETED =========="
        );
    }
}
