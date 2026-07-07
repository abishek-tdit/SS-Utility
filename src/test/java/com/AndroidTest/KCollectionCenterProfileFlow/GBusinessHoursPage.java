package com.AndroidTest.KCollectionCenterProfileFlow;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import java.time.Duration;
import java.util.Collections;
import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class GBusinessHoursPage extends BaseClassMobile {

    public void businessHours() {

        try {

            // Scroll down a little before clicking Business Hours
            System.out.println("Scrolling down...");

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence scroll = new Sequence(finger, 1);

            Dimension size = driver.manage().window().getSize();

            int startX = size.width / 2;
            int startY = (int) (size.height * 0.75);   // Start near bottom
            int endY = (int) (size.height * 0.55);      // Move upward a little

            scroll.addAction(finger.createPointerMove(
                    Duration.ZERO,
                    PointerInput.Origin.viewport(),
                    startX,
                    startY));

            scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

            scroll.addAction(finger.createPointerMove(
                    Duration.ofMillis(500),
                    PointerInput.Origin.viewport(),
                    startX,
                    endY));

            scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            driver.perform(Collections.singletonList(scroll));

            Thread.sleep(1000);

// Open Business Hours
            System.out.println("Opening Business Hours...");

            WebElement businessHours = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Business Hours")));

            businessHours.click();

            System.out.println("Business Hours page opened.");
            Thread.sleep(3000);

            // Click Edit Icon
            System.out.println("Clicking Edit icon...");

            WebElement edit = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.Button\").instance(1)")));

            edit.click();

            System.out.println("Edit mode opened.");
            Thread.sleep(3000);

//            // Disable Sunday
//            System.out.println("Disabling Sunday...");
//
//            WebElement sundaySwitch = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            AppiumBy.androidUIAutomator(
//                                    "new UiSelector().className(\"android.widget.Switch\").instance(0)")));
//
//            sundaySwitch.click();
//            System.out.println("Sunday disabled.");
//            Thread.sleep(3000);
//
//            // Click the Sunday row to enable again
//            WebElement sundayRow = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            AppiumBy.accessibilityId("Sunday")
//                    )
//            );
//
//            sundayRow.click();
//            System.out.println("Sunday enabled.");
//            Thread.sleep(3000);
//
//            // Click Start Time
//            System.out.println("Opening Sunday Start Time...");
//
//            WebElement startTime = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            AppiumBy.androidUIAutomator(
//                                    "new UiSelector().className(\"android.view.View\").instance(9)")));
//
//            startTime.click();
//            Thread.sleep(2000);
//
//            // Click OK
//            System.out.println("Confirming Start Time...");
//
//            WebElement okButton = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            AppiumBy.accessibilityId("OK")));
//
//            okButton.click();
//            System.out.println("Start Time updated.");
//            Thread.sleep(2000);
//
//            // Click End Time
//            System.out.println("Opening Sunday End Time...");
//
//            WebElement endTime = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            AppiumBy.androidUIAutomator(
//                                    "new UiSelector().className(\"android.view.View\").instance(10)")));
//
//            endTime.click();
//            Thread.sleep(2000);
//
//            // Switch to Text Input Mode
//            System.out.println("Switching to Text Input Mode...");
//
//            WebElement textInputMode = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            AppiumBy.accessibilityId("Switch to text input mode")));
//
//            textInputMode.click();
//            Thread.sleep(2000);
//
//            // Enter End Time (11 PM)
//            System.out.println("Entering End Time: 11 PM...");
//
//            WebElement hourField = wait.until(
//                    ExpectedConditions.visibilityOfElementLocated(
//                            AppiumBy.androidUIAutomator(
//                                    "new UiSelector().text(\"5\")")));
//
//            hourField.clear();
//            hourField.sendKeys("11");
//            Thread.sleep(1000);
//
//            // Click OK
//            System.out.println("Saving End Time...");
//
//            okButton = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            AppiumBy.accessibilityId("OK")));
//
//            okButton.click();
//            Thread.sleep(2000);


            // Scroll Down
            System.out.println("Scrolling Down...");

            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"
                    )
            );

            Thread.sleep(2000);

            // Scroll Up
            System.out.println("Scrolling Up...");

            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true)).scrollBackward()"
                    )
            );

            Thread.sleep(2000);
            // Click Update/Save Button
            System.out.println("Clicking Save button...");

            WebElement saveButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.Button\").instance(1)")));

            saveButton.click();
            System.out.println("Save button clicked.");
            Thread.sleep(2000);

            // Click Final OK Popup
            System.out.println("Confirming Success Popup...");

            WebElement finalOk = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("OK")));

            finalOk.click();

            System.out.println("Business Hours updated successfully.");
            Thread.sleep(3000);


        } catch (Exception e) {

            System.out.println("Business Hours Flow Failed.");
            e.printStackTrace();
        }
    }
}