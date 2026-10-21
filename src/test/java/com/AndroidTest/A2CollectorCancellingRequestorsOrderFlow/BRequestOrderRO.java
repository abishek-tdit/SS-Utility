package com.AndroidTest.A2CollectorCancellingRequestorsOrderFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import utilities.COrderDataDoorPickup;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BRequestOrderRO extends BaseClassMobile {

    public void clickFirstRequestOrder() throws Exception {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Click Request Orders (RO)
        WebElement requestOrders = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Request Orders (RO)")));

        requestOrders.click();
        ExtentTestListener.logStep("Request Orders (RO) clicked");
        Thread.sleep(3000);

//============================================================================================================//
        //ORDER NUMBER
//============================================================================================================//

        //Click ORDER NO
        String orderNumber = COrderDataDoorPickup.orderNumberDoorPickup;
        try {
            WebElement order = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector().descriptionContains(\""
                                    + orderNumber + "\"))"));
            order.click();
            ExtentTestListener.logStep("Clicked Order : " + orderNumber);

        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("Order not found : " + orderNumber);
        }
    }
}
