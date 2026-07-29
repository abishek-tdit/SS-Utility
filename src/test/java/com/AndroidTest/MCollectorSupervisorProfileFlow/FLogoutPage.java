package com.AndroidTest.MCollectorSupervisorProfileFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FLogoutPage extends BaseClassMobile {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    public void logoutFromDevice() throws InterruptedException {

        // Click Logout from Device
        ExtentTestListener.logStep("Clicking Logout from Device...");

        WebElement logoutDevice = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Logout from Device")));

        logoutDevice.click();

        ExtentTestListener.logStep("Logout from Device clicked.");

        Thread.sleep(2000);

        // Click Logout Popup
        ExtentTestListener.logStep("Confirming Logout...");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement logoutBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.Button[@content-desc='logout']")));

        driver.executeScript(
                "mobile: clickGesture",
                java.util.Map.of(
                        "elementId",
                        ((org.openqa.selenium.remote.RemoteWebElement) logoutBtn).getId()));

        ExtentTestListener.logStep("Logout confirmed successfully.");

        Thread.sleep(3000);
    }
}