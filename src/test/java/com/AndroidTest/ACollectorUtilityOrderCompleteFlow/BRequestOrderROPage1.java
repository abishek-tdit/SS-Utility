package com.AndroidTest.ACollectorUtilityOrderCompleteFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class BRequestOrderROPage1 extends BaseClassMobile {

    public void openLatestRequestOrder() {

        //Click Request Orders
        System.out.println("Navigating to Request Orders...");

        WebElement requestOrdersButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Request Orders (RO)")));
        requestOrdersButton.click();

        System.out.println("Request Orders Clicked Successfully");

//=======================================================================================================//
        // Click ORDER NO(change number for each order)
//=======================================================================================================//

        String orderNumber = "AB-RO-60469";

        By orderXpath = AppiumBy.xpath(
                "//android.view.View[contains(@content-desc,'" + orderNumber + "')]");

        WebElement order = wait.until(
                ExpectedConditions.elementToBeClickable(orderXpath));

        order.click();

        System.out.println("Clicked Order : " + orderNumber);
//=========================================================================================================//
    }
}