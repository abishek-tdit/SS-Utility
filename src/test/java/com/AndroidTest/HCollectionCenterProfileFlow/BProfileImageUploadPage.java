package com.AndroidTest.HCollectionCenterProfileFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BProfileImageUploadPage extends BaseClassMobile {

    public void uploadProfileImage() throws InterruptedException {

        try {

            // Click Photo Upload Icon
            ExtentTestListener.logStep("Clicking Photo Upload Icon...");

            WebElement uploadPhoto = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.ScrollView/android.view.View[2]")));

            driver.executeScript(
                    "mobile: clickGesture",
                    java.util.Map.of(
                            "x", 430,
                            "y", 380));

            ExtentTestListener.logStep("Photo Upload Icon Clicked");

            // Click Gallery
            ExtentTestListener.logStep("Clicking Gallery...");

            WebElement galleryBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Gallery")));

            galleryBtn.click();

            ExtentTestListener.logStep("Gallery Clicked");

            // Manual Image Selection
            ExtentTestListener.logStep("Please select image manually...");

            // Wait until Done button is available after image selection
            WebElement doneButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.Button\").instance(3)")
                      ));

            doneButton.click();

            ExtentTestListener.logStep("Done button clicked after image selection");

            ExtentTestListener.logStep("Profile Image Uploaded Successfully");

        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("Profile Image Upload Failed : " + e.getMessage());
                                throw new
                                          RuntimeException("Profile Image Upload Failed", e);
        }
    }
}