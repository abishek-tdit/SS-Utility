package com.AndroidTest.LCollectorSupervisorProfileFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CPhotoUploadPage extends BaseClassMobile {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    public void uploadProfilePhoto() throws InterruptedException {

        // Click Camera Icon
        ExtentTestListener.logStep("Clicking Camera Icon...");

        WebElement cameraIcon = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.view.View\").instance(7)")));

        cameraIcon.click();
        ExtentTestListener.logStep("Camera Icon Clicked");


        // Click Gallery
        ExtentTestListener.logStep("Clicking Gallery...");

        WebElement gallery = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Gallery")));

        gallery.click();
        ExtentTestListener.logStep("Gallery Clicked");

        // Manual Image Selection
        ExtentTestListener.logStep("Please select image manually...");

        // Wait until Done button is available after image selection
        WebElement doneButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().text(\"Done\")"
                        )
                )
        );

        doneButton.click();

        ExtentTestListener.logStep("Done button clicked after image selection");


        // Click OK Popup
        ExtentTestListener.logStep("Clicking OK Popup...");

        WebElement ok = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("OK")));

        ok.click();

        ExtentTestListener.logStep("Photo Uploaded Successfully");
    }
}