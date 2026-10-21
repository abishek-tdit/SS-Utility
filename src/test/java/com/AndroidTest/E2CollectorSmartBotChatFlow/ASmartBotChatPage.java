package com.AndroidTest.E2CollectorSmartBotChatFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ASmartBotChatPage extends BaseClassMobile {

    public void openSmartBotChat() throws Exception {

        try {

            //=========================================================
            // Click SmartBot Icon
            //=========================================================
            By smartBotIconLocator = AppiumBy.androidUIAutomator(
                    "new UiSelector().className(\"android.widget.ImageView\").instance(11)"
            );

            WebElement smartBotIcon = wait.until(
                    ExpectedConditions.elementToBeClickable(smartBotIconLocator)
            );

            smartBotIcon.click();

            ExtentTestListener.logStep("SmartBot icon clicked successfully.");
            Thread.sleep(3000);


            // Enter Message
            WebElement chatBox = wait.until
                    (ExpectedConditions.visibilityOfElementLocated
                            (AppiumBy.className("android.widget.EditText")));

            chatBox.click();
            chatBox.clear();
            chatBox.sendKeys("show next pickup");

            ExtentTestListener.logStep("Entered Message : show next pickup");

            Thread.sleep(2000);

            // Click Send Button
            WebElement sendButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath(
                                    "//android.view.View[@content-desc='SmartBot']/android.view.View[3]")));
            sendButton.click();

            ExtentTestListener.logStep("Clicked Send Button");

            Thread.sleep(3000);

            // Wait for Bot Response
            Thread.sleep(5000);

            // Enter "ok thank you"
            WebElement chatBox2 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.className("android.widget.EditText")));

            chatBox2.click();
            chatBox2.clear();
            chatBox2.sendKeys("ok thank you");

            ExtentTestListener.logStep("Entered Message : ok thank you");

            Thread.sleep(2000);

            // Click Send Button
            WebElement sendButton2 = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath(
                                    "//android.view.View[@content-desc='SmartBot']/android.view.View[3]")));

            sendButton2.click();

            ExtentTestListener.logStep("Sent Message : ok thank you");

            Thread.sleep(3000);
            driver.navigate().back();
            driver.navigate().back();

        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("❌ Failed in SmartBot Chat Flow");
            e.printStackTrace();
            throw e;
        }
    }
}