package com.AndroidTest.CCollectorProfileFlow;

import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BProfilePage {

    AndroidDriver driver;
    WebDriverWait wait;

    public BProfilePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void clickProfile() {

        WebElement profileBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("PROFILE")));

        profileBtn.click();

        ExtentTestListener.logStep("Profile clicked successfully");
    }
}