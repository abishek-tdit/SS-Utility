package com.AndroidTest.E1CollectorChatWithSupervisorFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public class EChatCollectorPage extends BaseClassMobile {

    public void scrollToViewTeamPerformance() throws InterruptedException {

        WebElement card = driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))"
                                + ".scrollIntoView(new UiSelector().descriptionContains(\"View Team Performance\"));"));

        Rectangle r = card.getRect();
        // Tap slightly below the center
        int x = r.getX() + r.getWidth() / 2;
        int y = r.getY() + (int) (r.getHeight() * 0.80);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);

        tap.addAction(finger.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(tap));

        // Locate Charelsind
        boolean found = false;

        while (!found) {

            try {
                // Locate TDIT chat icon
                WebElement chatIcon = driver.findElement(
                        AppiumBy.xpath(
                                "//android.view.View[contains(@content-desc,'TDIT')]/android.widget.ImageView[3]"));

                chatIcon.click();
                ExtentTestListener.logStep("✅ Clicked TDIT Chat Icon");
                found = true;

            } catch (Exception e) {

                // Scroll down
                driver.executeScript("mobile: swipeGesture", java.util.Map.of(
                        "left", 350,
                        "top", 350,
                        "width", 50,
                        "height", 900,
                        "direction", "up",
                        "percent", 0.8
                ));

                Thread.sleep(1500);
            }
        }

//       ExtentTestListener.logStep("Play Audio Manually");
//        Thread.sleep(15000);
//
//        ExtentTestListener.logStep("Click Audio Recorder Manually");
//
//        Thread.sleep(23000);
//
//        ExtentTestListener.logStep("Audio recorded for 15 seconds and sent successfully.");

        // Type Message
        WebElement messageBox = driver.findElement(
                AppiumBy.className("android.widget.EditText"));

        messageBox.click();
        messageBox.sendKeys("you are not online");

        Thread.sleep(1000);

        // Hide Keyboard
        try {
            driver.hideKeyboard();
        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("Keyboard already hidden");
        }

        Thread.sleep(2000);

        // Click Send Button using coordinates from Inspector
        driver.executeScript(
                "mobile: clickGesture",
                java.util.Map.of(
                        "x", 644,
                        "y", 1420));

        ExtentTestListener.logStep("Send button clicked successfully.");
        Thread.sleep(6000);

        //CLICK BACK BUTTON

        WebElement backButton = driver.findElement(
                AppiumBy.className("android.widget.Button"));

        backButton.click();

        ExtentTestListener.logStep("Clicked Back Button");

        Thread.sleep(2000);

        //CLICK GO BACK POPUP

        WebElement goBack = driver.findElement(
                AppiumBy.accessibilityId("Go Back"));

        goBack.click();

        ExtentTestListener.logStep("Clicked Go Back");

        Thread.sleep(2000);

        //CLICK BACK AGAIN
        WebElement backAgain = driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.view.View\").instance(5)"));

        backAgain.click();

        ExtentTestListener.logStep("Clicked Back Again");
    }
}