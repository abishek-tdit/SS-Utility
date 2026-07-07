package com.AndroidTest.LCollectorSupervisorProfileFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CPhotoUploadPage extends BaseClassMobile {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    public void uploadProfilePhoto() throws InterruptedException {

        // Click Camera Icon
        System.out.println("Clicking Camera Icon...");

        WebElement cameraIcon = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.view.View\").instance(7)")));

        cameraIcon.click();
        System.out.println("Camera Icon Clicked");


        // Click Gallery
        System.out.println("Clicking Gallery...");

        WebElement gallery = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Gallery")));

        gallery.click();
        System.out.println("Gallery Clicked");


        // Wait for Manual Photo Selection
        System.out.println("Please select the photo manually.");
        System.out.println("Waiting time 10 sec...");
        Thread.sleep(10000);


        // Click Done Button
        System.out.println("Clicking Done Button...");

        WebElement done = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.widget.Button\").instance(6)")));

        done.click();
        System.out.println("Done Button Clicked");


        // Click OK Popup
        System.out.println("Clicking OK Popup...");

        WebElement ok = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("OK")));

        ok.click();

        System.out.println("Photo Uploaded Successfully");
    }
}