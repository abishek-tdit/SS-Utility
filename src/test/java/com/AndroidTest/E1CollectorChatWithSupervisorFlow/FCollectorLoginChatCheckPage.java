package com.AndroidTest.E1CollectorChatWithSupervisorFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class FCollectorLoginChatCheckPage extends BaseClassMobile {

    public void login(String mobileNumber, String password) throws InterruptedException {

        try {

            // Mobile Number
            ExtentTestListener.logStep("Entering Mobile Number...");

            WebElement mobileField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.EditText\").instance(0)")));

            mobileField.click();
            mobileField.clear();
            mobileField.sendKeys(mobileNumber);

            // Password
            ExtentTestListener.logStep("Entering Password...");

            WebElement passwordField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.EditText\").instance(1)")));

            passwordField.click();
            passwordField.clear();
            passwordField.sendKeys(password);

            driver.hideKeyboard();

            // Sign In
            ExtentTestListener.logStep("Clicking Sign In Button...");

            WebElement signInButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Sign In")));

            signInButton.click();

            ExtentTestListener.logStep("Login Button Clicked Successfully");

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

            WebElement contact = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().descriptionContains(\"Charlesind\")")));

            contact.click();
            ExtentTestListener.logStep("Clicked Charlesind");

            Thread.sleep(5000);
            driver.navigate().back();

//            System.out.println("Play Audio Manually");
//            Thread.sleep(15000);

            //Go Back Popup
            WebElement goBackBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Go Back")));

            goBackBtn.click();

            ExtentTestListener.logStep("Go Back button clicked");
//            driver.navigate().back();
        }
        catch (Exception e)
        {

            ExtentTestListener.logStep("Login Failed : " + e.getMessage());
            throw new RuntimeException("Login Flow Failed", e);
        }
    }
}