package com.AndroidTest.B2CollectorRescheduleOrderRequestFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class CLogoutPage extends BaseClassMobile {

    AndroidDriver driver;
    WebDriverWait wait;

    public CLogoutPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void clearStorage() throws Exception {
        //Click PROFILE
        WebElement profile = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("PROFILE")));

        profile.click();
        ExtentTestListener.logStep("Clicked PROFILE");

        Thread.sleep(2000);

//=========================================================
// Scroll down until "Logout from Device" is visible
//=========================================================
        scrollDown();
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(" +
                                "new UiSelector().description(\"Logout from Device\")" +
                                ")"
                )
        );

        ExtentTestListener.logStep("Scrolled to Logout from Device");

//=========================================================
// Click "Logout from Device"
//=========================================================

        WebElement logoutFromDevice = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Logout from Device")
                )
        );

        logoutFromDevice.click();

        ExtentTestListener.logStep("Clicked Logout from Device");

//=========================================================
// Wait for Logout Confirmation Popup
//=========================================================

        By logoutButton = AppiumBy.xpath(
                "//android.widget.Button[@content-desc='Logout']"
        );

        WebElement logout = wait.until(
                ExpectedConditions.visibilityOfElementLocated(logoutButton)
        );

        ExtentTestListener.logStep("Logout confirmation popup displayed");

//=========================================================
// Click Logout
//=========================================================

        try {

            logout.click();

            ExtentTestListener.logStep(
                    "Clicked Logout confirmation button successfully."
            );

        } catch (Exception e) {

            Map<String, Object> params = new HashMap<>();
            params.put("x", 560);
            params.put("y", 924);

            driver.executeScript(
                    "mobile: clickGesture",
                    params
            );

            ExtentTestListener.logStep(
                    "Clicked Logout confirmation button using coordinate tap."
            );
        }
    }
}