package com.AndroidTest.B2CollectorRescheduleOrderRequestFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;

import utilities.DOrderDataReschedule;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ARequestOrderRO extends BaseClassMobile {

    public void clickRequestOrder() throws Exception {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));


        Thread.sleep(4000);
        // Click Request Orders (RO)
        WebElement requestOrders = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.xpath("//android.view.View[@content-desc='Request Orders (RO)']")));

        requestOrders.click();

        ExtentTestListener.logStep("Request Orders (RO) clicked");

        // Wait for orders to load
        wait.until(driver -> driver.getPageSource().contains("Request"));
//============================================================================================================//
    //Click ORDER NO
//===========================================================================================================//
        String orderNumber = DOrderDataReschedule.orderNumberReschedule;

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
//===========================================================================================================//
//===========================================================================================================//
        }
    }
}
