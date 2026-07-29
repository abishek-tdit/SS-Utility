package com.AndroidTest.KCollectorProfileFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CProfileImageUploadPage extends BaseClassMobile {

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
                            "y", 380 ));

            ExtentTestListener.logStep("✅ Photo Upload Icon Clicked");

            // Click Gallery
            ExtentTestListener.logStep("Clicking Gallery...");

            WebElement galleryBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Gallery")));
            galleryBtn.click();

            ExtentTestListener.logStep("✅ Gallery Clicked");

            // Wait for manual image selection
            ExtentTestListener.logStep("⏳ Please select image manually...");
            Thread.sleep(20000);


            // Click Done Button
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            WebElement doneBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.Button\").instance(3)")
                    ));

            doneBtn.click();

            ExtentTestListener.logStep("✅ Done Button Clicked");

            Thread.sleep(2000);

            // Click OK Popup
            ExtentTestListener.logStep("Clicking OK Popup...");

            WebElement okBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("OK")));
            okBtn.click();

            ExtentTestListener.logStep("✅ Profile Image Uploaded Successfully");

            Thread.sleep(2000);
        }
        catch (Exception e) {

            ExtentTestListener.logStep("❌ Profile Image Upload Failed : " + e.getMessage());
            throw new RuntimeException("Profile Image Upload Failed", e);
        }
    }
}