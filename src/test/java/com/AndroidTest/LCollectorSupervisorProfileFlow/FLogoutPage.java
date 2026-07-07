package com.AndroidTest.LCollectorSupervisorProfileFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FLogoutPage extends BaseClassMobile {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    public void logoutFromDevice() throws InterruptedException {

        // Click Logout from Device
        System.out.println("Clicking Logout from Device...");

        WebElement logoutDevice = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Logout from Device")
                )
        );

        logoutDevice.click();

        System.out.println("Logout from Device clicked.");

        Thread.sleep(2000);

        // Click Logout Popup
        System.out.println("Confirming Logout...");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement logoutBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.Button[@content-desc='logout']")
                )
        );

        driver.executeScript(
                "mobile: clickGesture",
                java.util.Map.of(
                        "elementId",
                        ((org.openqa.selenium.remote.RemoteWebElement) logoutBtn).getId()
                )
        );

        System.out.println("Logout confirmed successfully.");

        Thread.sleep(3000);
    }
}