package com.AndroidTest.ACollectorUtilityOrderCompleteFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class ERequestOrderROPage2 extends BaseClassMobile {

    public void completeOrder() throws Exception {

        //Again Click Request Orders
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

        System.out.println("Clicking Order : " + orderNumber);

        WebElement order = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.view.View[contains(@content-desc,'" + orderNumber + "')]")));

        order.click();

        System.out.println("Order clicked successfully.");
//==========================================================================================================//

        // Check whether Proceed to complete is already visible
        boolean found = false;

        try {
            driver.findElement(AppiumBy.accessibilityId("Proceed to complete"));
            found = true;
        } catch (Exception ignored) {
        }

        while (!found) {

            System.out.println("Scrolling...");

            Dimension size = driver.manage().window().getSize();

            int startX = size.width / 2;
            int startY = (int) (size.height * 0.80);
            int endY = (int) (size.height * 0.30);

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

            Sequence swipe = new Sequence(finger, 1);

            swipe.addAction(finger.createPointerMove(
                    Duration.ZERO,
                    PointerInput.Origin.viewport(),
                    startX,
                    startY));

            swipe.addAction(finger.createPointerDown(
                    PointerInput.MouseButton.LEFT.asArg()));

            swipe.addAction(finger.createPointerMove(
                    Duration.ofMillis(700),
                    PointerInput.Origin.viewport(),
                    startX,
                    endY));

            swipe.addAction(finger.createPointerUp(
                    PointerInput.MouseButton.LEFT.asArg()));

            driver.perform(Collections.singletonList(swipe));

            Thread.sleep(1000);

            try {
                driver.findElement(AppiumBy.accessibilityId("Proceed to complete"));
                found = true;
            } catch (Exception ignored) {
            }
        }

        driver.findElement(AppiumBy.accessibilityId("Proceed to complete")).click();

        System.out.println("Proceed to complete clicked");

        //Click proceed to order
        WebElement proceed2 = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Proceed to Order")));
        proceed2.click();
        System.out.println("Proceed to Order (Page 2) clicked");
    }
}