package com.AndroidTest.PCollectorChatWithSupervisorFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class GCollectorLoginChatCheckPage extends BaseClassMobile {

    public void login(String mobileNumber, String password) throws InterruptedException {

        try {

            // Mobile Number
            System.out.println("Entering Mobile Number...");

            WebElement mobileField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.EditText\").instance(0)")));

            mobileField.click();
            mobileField.clear();
            mobileField.sendKeys(mobileNumber);

            // Password
            System.out.println("Entering Password...");

            WebElement passwordField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.EditText\").instance(1)")));

            passwordField.click();
            passwordField.clear();
            passwordField.sendKeys(password);

            driver.hideKeyboard();

            // Sign In
            System.out.println("Clicking Sign In Button...");

            WebElement signInButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Sign In")));

            signInButton.click();

            System.out.println("Login Button Clicked Successfully");
            // Scroll down and click Chat with Supervisor
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector().description(\"Chat with Supervisor\"))"));

            WebElement chatWithSupervisor = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Chat with Supervisor")));

            chatWithSupervisor.click();

            System.out.println("Clicked Chat with Supervisor");

            WebElement contact = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().descriptionContains(\"Abishek\")")));

            contact.click();
            System.out.println("Clicked Abishek");

            driver.navigate().back();

//            System.out.println("Play Audio Manually");
//            Thread.sleep(15000);

            //Go Back Popup
            WebElement goBackBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Go Back")));

            goBackBtn.click();

            System.out.println("Go Back button clicked");
            driver.navigate().back();
        }

        catch (Exception e) {

            System.out.println("Login Failed : " + e.getMessage());
            throw new RuntimeException("Login Flow Failed", e);
        }
    }
}