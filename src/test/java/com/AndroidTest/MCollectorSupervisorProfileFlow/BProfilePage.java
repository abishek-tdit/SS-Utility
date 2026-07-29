package com.AndroidTest.MCollectorSupervisorProfileFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.interactions.Pause;

import java.time.Duration;
import java.util.Collections;

public class BProfilePage extends BaseClassMobile {

    public void openProfile() throws Exception {

        ExtentTestListener.logStep("Clicking PROFILE button...");

        // Locate Profile
        WebElement profile = driver.findElement(
                AppiumBy.accessibilityId("Profile"));

        // Perform Touch Action
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);

        tap.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.fromElement(profile),
                10,
                10));

        tap.addAction(finger.createPointerDown(
                PointerInput.MouseButton.LEFT.asArg()));

        tap.addAction(new Pause(finger, Duration.ofMillis(300)));

        tap.addAction(finger.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(tap));

        Thread.sleep(5000);

        ExtentTestListener.logStep("Profile Click Action Completed.");
    }
}