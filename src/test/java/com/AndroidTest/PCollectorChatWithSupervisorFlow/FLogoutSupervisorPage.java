package com.AndroidTest.PCollectorChatWithSupervisorFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;
import java.util.Map;

public class FLogoutSupervisorPage extends BaseClassMobile {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    public void logoutFromDevice() throws InterruptedException {

        //Click Profile
        WebElement profile = driver.findElement(AppiumBy.accessibilityId("Profile"));

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);

        tap.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.fromElement(profile),
                10,
                10));

        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(new Pause(finger, Duration.ofMillis(300)));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(tap));

        Thread.sleep(5000);

        // Scroll until Logout from Device is visible
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))"
                                + ".scrollIntoView(new UiSelector().description(\"Logout from Device\"))"
                )
        );

        Thread.sleep(1000);

// Click Logout from Device
        WebElement logoutDevice = driver.findElement(
                AppiumBy.accessibilityId("Logout from Device")
        );

        logoutDevice.click();

        System.out.println("Logout From Device Clicked");

        // Click Logout confirmation popup
        System.out.println("Confirming Logout...");

        WebElement logoutBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.Button[@content-desc='logout']")
                )
        );

        // Flutter-compatible click
        driver.executeScript(
                "mobile: clickGesture",
                Map.of(
                        "elementId",
                        ((RemoteWebElement) logoutBtn).getId()
                )
        );

        System.out.println("Logout confirmed successfully.");

        Thread.sleep(3000);
    }
}