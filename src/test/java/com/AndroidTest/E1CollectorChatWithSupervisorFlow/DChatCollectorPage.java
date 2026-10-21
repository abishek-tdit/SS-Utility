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

public class DChatCollectorPage extends BaseClassMobile {

    public void scrollToViewTeamPerformance() throws InterruptedException {
        WebElement card = driver.findElement(AppiumBy.androidUIAutomator
                ("new UiScrollable(new UiSelector().scrollable(true))"
                                + ".scrollIntoView("
                                + "new UiSelector().descriptionContains(\"View Team Performance\")"
                                + ")"));

        System.out.println("View Team Performance found.");


        PointerInput finger =
                new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence scroll = new Sequence(finger, 0);

//---------------------------------------------------------
// Move finger to START position
//---------------------------------------------------------

        scroll.addAction(
                finger.createPointerMove(
                        Duration.ZERO,
                        PointerInput.Origin.viewport(),
                        360,
                        900
                )
        );

//---------------------------------------------------------
// Finger DOWN
//---------------------------------------------------------

        scroll.addAction(
                finger.createPointerDown(
                        PointerInput.MouseButton.LEFT.asArg()
                )
        );

//---------------------------------------------------------
// SWIPE UP 300 PIXELS
// 900 -> 600
//---------------------------------------------------------

        scroll.addAction(
                finger.createPointerMove(
                        Duration.ofMillis(800),
                        PointerInput.Origin.viewport(),
                        360,
                        600
                )
        );

//---------------------------------------------------------
// Finger UP
//---------------------------------------------------------

        scroll.addAction(
                finger.createPointerUp(
                        PointerInput.MouseButton.LEFT.asArg()
                )
        );

//---------------------------------------------------------
// Perform swipe
//---------------------------------------------------------

        driver.perform(Collections.singletonList(scroll));

        System.out.println("Extra 3 cm scroll completed.");

//=========================================================
// FIND ELEMENT AGAIN AFTER EXTRA SCROLL
//=========================================================

        card = driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().descriptionContains(\"View Team Performance\")"
                )
        );

        System.out.println("View Team Performance located after extra scroll.");

//=========================================================
// GET UPDATED ELEMENT BOUNDS
//=========================================================

        Rectangle r = card.getRect();

        System.out.println("Card X      : " + r.getX());
        System.out.println("Card Y      : " + r.getY());
        System.out.println("Card Width  : " + r.getWidth());
        System.out.println("Card Height : " + r.getHeight());

//=========================================================
// CALCULATE TAP POSITION
//=========================================================

        int x = r.getX() + (r.getWidth() / 2);

// Tap at 70% of the card
        int y = r.getY() + (int) (r.getHeight() * 0.70);

        System.out.println("Tap X : " + x);
        System.out.println("Tap Y : " + y);

//=========================================================
// TAP VIEW TEAM PERFORMANCE
//=========================================================

        Sequence tap = new Sequence(finger, 0);

        tap.addAction(
                finger.createPointerMove(
                        Duration.ZERO,
                        PointerInput.Origin.viewport(),
                        x,
                        y
                )
        );

        tap.addAction(
                finger.createPointerDown(
                        PointerInput.MouseButton.LEFT.asArg()
                )
        );

        tap.addAction(
                finger.createPointerUp(
                        PointerInput.MouseButton.LEFT.asArg()
                ));

        driver.perform(Collections.singletonList(tap));

        System.out.println(
                "View Team Performance tapped successfully.");


        // Locate Ragul
        boolean found = false;

        while (!found) {

            try {
                // Locate Ragul chat icon
                WebElement chatIcon = driver.findElement(
                        AppiumBy.xpath(
                                "//android.view.View[contains(@content-desc,'Rahuu')]/android.widget.ImageView[3]"));

                chatIcon.click();
                ExtentTestListener.logStep("Clicked Rahuu Chat Icon");
                found = true;

            } catch (Exception e) {

                // Scroll down
                driver.executeScript("mobile: swipeGesture", java.util.Map.of
                                ("left", 150,
                                "top", 450,
                                "width", 550,
                                "height", 700,
                                "direction", "up",
                                "percent", 0.35 ) );
                Thread.sleep(700);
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