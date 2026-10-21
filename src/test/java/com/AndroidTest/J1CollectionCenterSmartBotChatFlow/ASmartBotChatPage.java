package com.AndroidTest.J1CollectionCenterSmartBotChatFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ASmartBotChatPage extends BaseClassMobile {

    public void openSmartBotChat() throws InterruptedException {

        try {

            // Click SmartBot Icon
            ExtentTestListener.logStep("Clicking SmartBot Icon...");

            WebElement smartBotIcon = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.ImageView\").instance(1)")));

            smartBotIcon.click();

            ExtentTestListener.logStep("SmartBot Opened Successfully");

            // Type First Message
            WebElement chatBox = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.className("android.widget.EditText")));

            chatBox.click();
            chatBox.clear();
            chatBox.sendKeys("where is my collector?");

            driver.hideKeyboard();

            // 1st Send Button
            ExtentTestListener.logStep("Clicking Send Button...");

            WebElement sendButton1 = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.view.View\").instance(9)")));

            sendButton1.click();

            // Wait for SmartBot Reply
            ExtentTestListener.logStep("Waiting for SmartBot Reply...");
            Thread.sleep(8000);

            // Type Second Message
            chatBox = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.className("android.widget.EditText")));

            chatBox.click();
            chatBox.clear();
            chatBox.sendKeys("ok");

            driver.hideKeyboard();

            // 2nd Send Button Again
            ExtentTestListener.logStep("Clicking Send Button...");

            WebElement sendButton2 = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.view.View[@content-desc='SmartBot']/android.view.View[3]")));

            sendButton2.click();

            // Wait for SmartBot Reply
            ExtentTestListener.logStep("Waiting for SmartBot Reply...");
            Thread.sleep(8000);

            // Type 3rd Message
            chatBox = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.className("android.widget.EditText")));

            chatBox.click();
            chatBox.clear();
            chatBox.sendKeys("Yes..Help With Order Status");

            driver.hideKeyboard();

            // 3rd Send Button Again
            ExtentTestListener.logStep("Clicking Send Button...");

            WebElement sendButton3 = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.view.View[@content-desc='SmartBot']/android.view.View[3]")));

            sendButton3.click();

            Thread.sleep(5000);

            driver.navigate().back();

        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("SmartBot Chat Failed : " + e.getMessage());
            throw new RuntimeException("SmartBot Chat Flow Failed", e);
        }
    }
}