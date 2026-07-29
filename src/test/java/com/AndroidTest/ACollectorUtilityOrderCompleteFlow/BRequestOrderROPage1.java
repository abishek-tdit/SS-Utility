package com.AndroidTest.ACollectorUtilityOrderCompleteFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import Utility.OrderData;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BRequestOrderROPage1 extends BaseClassMobile {

    public void openLatestRequestOrder() {

        //Click Request Orders
        ExtentTestListener.logStep("Navigating to Request Orders...");

        WebElement requestOrdersButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Request Orders (RO)")));
        requestOrdersButton.click();

        ExtentTestListener.logStep("Request Orders Clicked Successfully");

//        //Assigned
//        driver.findElement(
//                AppiumBy.accessibilityId("Assigned\nTab 2 of 4")
//        ).click();
//
//         ExtentTestListener.logStep("Clicked Assigned Tab");

//=======================================================================================================//
        //Click ORDER NO(change number for each order)
//=======================================================================================================//
        String orderNumber = OrderData.orderNumber;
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
//=========================================================================================================//
//=========================================================================================================//
