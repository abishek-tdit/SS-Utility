package com.AndroidTest.CCollectorNavigateToCollectionCenterFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static Base.BaseClassMobile.wait;

public class BCollectorNavigateToCollectionCenterDOPage extends BaseClassMobile {

    public void openAcceptedDeliveryOrders() throws Exception {

        try {

            System.out.println("Clicking Delivery Orders (DO)...");

            WebElement deliveryOrders = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Delivery Orders (DO)")));

            deliveryOrders.click();

            Thread.sleep(2000);

            System.out.println("Clicking Accepted Tab...");

            WebElement acceptedTab = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().descriptionContains(\"Accepted\")")));

            acceptedTab.click();
            System.out.println("Accepted Tab Clicked Successfully");

            Thread.sleep(2000);

            // Click First Order from Accepted List
            System.out.println("Clicking Order Details...");

            WebElement orderDetails = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("(//android.view.View[contains(@content-desc,'AB-DO-')])[1]")));

            orderDetails.click();
            Thread.sleep(2000);

            // Click Start Navigation
            System.out.println("Clicking Start Navigation...");

            WebElement startNavigation = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Start Navigation")));

            startNavigation.click();
            Thread.sleep(6000);

            // Second Start Navigation Click (Next Page)
            System.out.println("Clicking Second Start Navigation...");

            WebElement secondStartNavigation = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Start Navigation")));

            secondStartNavigation.click();

            System.out.println("Second Start Navigation Clicked Successfully");

            Thread.sleep(5000);

            // Click Reached Destination
            System.out.println("Clicking Reached Destination...");

            WebElement reachedDestination = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Reached Destination")));

            reachedDestination.click();
            Thread.sleep(4000);

            // Click OK Popup
            System.out.println("Clicking OK Popup...");

            WebElement okButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("OK")));

            okButton.click();
            Thread.sleep(2000);

            System.out.println("Navigation completed successfully.");

            // Click Back
            System.out.println("Clicking Back Button...");

            WebElement backButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.view.View\").instance(6)")));

            backButton.click();

            Thread.sleep(2000);

            System.out.println("Back Button Clicked Successfully");


        }
        catch (Exception e) {

            System.out.println("Error while opening Accepted Delivery Orders: "
                    + e.getMessage());

            throw e;
        }
    }
}