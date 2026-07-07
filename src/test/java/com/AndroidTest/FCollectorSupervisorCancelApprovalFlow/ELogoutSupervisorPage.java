package com.AndroidTest.FCollectorSupervisorCancelApprovalFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;

public class ELogoutSupervisorPage extends BaseClassMobile {

    public void logoutSupervisor() throws Exception {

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

        System.out.println("✅ Logout From Device Clicked");

        // Click Logout Popup
            Thread.sleep(3000);

            WebElement logoutBtn = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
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

            System.out.println("Logout Clicked");

        Thread.sleep(3000);

        System.out.println("Supervisor Logout Completed");
    }
}