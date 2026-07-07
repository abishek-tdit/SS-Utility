package com.AndroidTest.QCollectorSmartBotChatFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BSmartBotChatPage extends BaseClassMobile {

    public void openSmartBotChat() throws Exception {

        try {

            // Click SmartBot Logo
            WebElement smartBotLogo = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath(
                                    "//android.widget.FrameLayout[@resource-id='android:id/content']" +
                                            "/android.widget.FrameLayout/android.widget.FrameLayout" +
                                            "/android.view.View/android.view.View/android.view.View" +
                                            "/android.view.View/android.view.View/android.view.View" +
                                            "/android.widget.ImageView[4]"
                            )
                    )
            );

            smartBotLogo.click();

            System.out.println("✅ Clicked SmartBot Logo");

            Thread.sleep(3000);


            // Enter Message
            WebElement chatBox = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.className("android.widget.EditText")
                    )
            );

            chatBox.click();
            chatBox.clear();
            chatBox.sendKeys("show next pickup");

            System.out.println("✅ Entered Message : show next pickup");

            Thread.sleep(2000);

            // Click Send Button
            WebElement sendButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath(
                                    "//android.view.View[@content-desc='SmartBot']/android.view.View[3]"
                            )
                    )
            );

            sendButton.click();

            System.out.println("✅ Clicked Send Button");

            Thread.sleep(3000);

            // Wait for Bot Response
            Thread.sleep(5000);

// Enter "ok thank you"
            WebElement chatBox2 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.className("android.widget.EditText")
                    )
            );

            chatBox2.click();
            chatBox2.clear();
            chatBox2.sendKeys("ok thank you");

            System.out.println("✅ Entered Message : ok thank you");

            Thread.sleep(2000);

// Click Send Button
            WebElement sendButton2 = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath(
                                    "//android.view.View[@content-desc='SmartBot']/android.view.View[3]"
                            )
                    )
            );

            sendButton2.click();

            System.out.println("✅ Sent Message : ok thank you");

            Thread.sleep(3000);

        } catch (Exception e) {

            System.out.println("❌ Failed in SmartBot Chat Flow");
            e.printStackTrace();
            throw e;
        }
    }
}