package com.AndroidTest.E1CollectorChatWithSupervisorFlow;
import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AChatSupervisorPage extends BaseClassMobile {

    public void chatWithSupervisor() {

        try {
            // Scroll down and click Chat with Supervisor
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector().description(\"Chat with Supervisor\"))"));

            WebElement chatWithSupervisor = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Chat with Supervisor")));

            chatWithSupervisor.click();

            ExtentTestListener.logStep("Clicked Chat with Supervisor");

            //
            WebElement contact = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().descriptionContains(\"Charlesind\")")));

            contact.click();
            ExtentTestListener.logStep("Clicked Charlesind");

            // Enter message
            WebElement messageBox = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.className("android.widget.EditText")));

            messageBox.click();
            messageBox.clear();
            messageBox.sendKeys("I'm on the way");

            ExtentTestListener.logStep("Entered message: I'm on the way");

            // Click Send Icon
            WebElement sendIcon = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.view.View\").instance(11)")));

            sendIcon.click();

            ExtentTestListener.logStep("Clicked Send Icon");
            // Hide Keyboard
            try {
                driver.hideKeyboard();
            }
            catch (Exception e)
            {
                ExtentTestListener.logStep("Keyboard already hidden");
            }
            Thread.sleep(1500);

//           ExtentTestListener.logStep("Click Audio Recorder Manually");
//
//            Thread.sleep(23000);
//
//           ExtentTestListener.logStep("Audio recorded for 15 seconds and sent successfully.");

            driver.navigate().back();

            //Go Back Popup
            WebElement goBackBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Go Back")));

            goBackBtn.click();

            ExtentTestListener.logStep("Go Back button clicked");
        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("Failed in Chat With Supervisor flow");
            e.printStackTrace();
        }
    }
}