package com.AndroidTest.PCollectorChatWithSupervisorFlow;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import java.time.Duration;
import java.util.Collections;
import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.interactions.Pause;
import java.util.List;

public class BChatSupervisorPage extends BaseClassMobile {

    public void chatWithSupervisor() {

        try {
            // Scroll down and click Chat with Supervisor
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector().description(\"Chat with Supervisor\"))"
                    )
            );

            WebElement chatWithSupervisor = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Chat with Supervisor")
                    )
            );

            chatWithSupervisor.click();

            System.out.println("Clicked Chat with Supervisor");

            WebElement contact = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().descriptionContains(\"Abishek\")"
                            )
                    )
            );

            contact.click();
            System.out.println("Clicked Abishek");

            // Enter message
            WebElement messageBox = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.className("android.widget.EditText")
                    )
            );

            messageBox.click();
            messageBox.clear();
            messageBox.sendKeys("I'm on the way");

            System.out.println("Entered message: I'm on the way");

            // Click Send Icon
            WebElement sendIcon = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.view.View\").instance(11)"
                            )
                    )
            );

            sendIcon.click();

            System.out.println("Clicked Send Icon");
            // Hide Keyboard
            try {
                driver.hideKeyboard();
            } catch (Exception e) {
                System.out.println("Keyboard already hidden");
            }

            Thread.sleep(1500);

//            System.out.println("Click Audio Recorder Manually");
//
//            Thread.sleep(23000);
//
//            System.out.println("Audio recorded for 15 seconds and sent successfully.");

            driver.navigate().back();

            //Go Back Popup
            WebElement goBackBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Go Back")
                    )
            );

            goBackBtn.click();

            System.out.println("Go Back button clicked");
        }
        catch (Exception e) {

            System.out.println("Failed in Chat With Supervisor flow");
            e.printStackTrace();
        }
    }
}