package com.AndroidTest.ECollectorCancellingRequestorsOrderFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BRequestOrderRO extends BaseClassMobile {

    public void clickFirstRequestOrder() throws Exception {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Click Request Orders (RO)
        WebElement requestOrders = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Request Orders (RO)")
                )
        );

        requestOrders.click();
        System.out.println("✅ Request Orders (RO) clicked");

        // Wait for orders to load
        Thread.sleep(3000);

        // Get all order cards
        List<WebElement> orders = driver.findElements(
                AppiumBy.xpath(
                        "//android.view.View[contains(@content-desc,'Request Order')]"
                )
        );

        if (orders.size() > 0) {

            WebElement firstOrder = orders.get(0);

            System.out.println("First Order Found:");
            System.out.println(firstOrder.getAttribute("content-desc"));

            firstOrder.click();

            System.out.println("✅ First (Latest) Order Clicked Successfully");

        } else {

            throw new RuntimeException("❌ No Request Orders Found");

        }
    }
}