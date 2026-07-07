package com.AndroidTest.JCollectorProfileFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CProfileImageUploadPage extends BaseClassMobile {

    public void uploadProfileImage() throws InterruptedException {

        try {

            // Click Photo Upload Icon
            System.out.println("Clicking Photo Upload Icon...");

            WebElement uploadPhoto = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.ScrollView/android.view.View[2]")));

            driver.executeScript(
                    "mobile: clickGesture",
                    java.util.Map.of(
                            "x", 430,
                            "y", 380 ));

            System.out.println("✅ Photo Upload Icon Clicked");

            // Click Gallery
            System.out.println("Clicking Gallery...");

            WebElement galleryBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Gallery")));
            galleryBtn.click();

            System.out.println("✅ Gallery Clicked");

            // Wait for manual image selection
            System.out.println("⏳ Please select image manually...");
            Thread.sleep(20000);

            // Click Done Button
            System.out.println("Clicking Done Button...");

            WebElement doneBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.Button\").instance(6)")));
            doneBtn.click();

            System.out.println("✅ Done Button Clicked");

            Thread.sleep(2000);

            // Click OK Popup
            System.out.println("Clicking OK Popup...");

            WebElement okBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("OK")));
            okBtn.click();

            System.out.println("✅ Profile Image Uploaded Successfully");

            Thread.sleep(2000);
        }
        catch (Exception e) {

            System.out.println("❌ Profile Image Upload Failed : " + e.getMessage());
            throw new RuntimeException("Profile Image Upload Failed", e);
        }
    }
}