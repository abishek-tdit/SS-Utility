package com.AndroidTest.DCollectionCenterUpdateQuantityFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static Base.BaseClassMobile.wait;

public class BPickupQuantityOrdersPage extends BaseClassMobile {

    public void clickPickupQuantityOrders() throws InterruptedException {

        try {

            // Click Pickup Quantity Orders
            System.out.println("Clicking Pickup Quantity Orders...");

            WebElement pickupQuantityOrders = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().descriptionContains(\"Pickup Quantity Orders\")")));

            pickupQuantityOrders.click();
            Thread.sleep(2000);

            System.out.println("Pickup Quantity Orders clicked successfully.");

            // Click First Available Order
            System.out.println("Clicking First Order...");

            WebElement order = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("(//android.view.View[contains(@content-desc,'AB-DO-')])[1]")));

            order.click();
            Thread.sleep(2000);

            // Click Update Quantity
            System.out.println("Clicking Update Quantity...");

            WebElement updateQuantity = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Update Quantity")));

            updateQuantity.click();
            Thread.sleep(2000);

            // Click KG Textbox
            WebElement weightField = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            AppiumBy.className("android.widget.EditText")
                    )
            );

            weightField.click();
            Thread.sleep(800);
            weightField.clear();
            weightField.sendKeys("15");

            System.out.println("Weight entered: 15 KG");

            //Hide Keyboard
            try {
                driver.hideKeyboard();
            } catch (Exception ignored) {
            }

            Thread.sleep(2000);

            // Click Submit
            System.out.println("Clicking Submit...");

            WebElement submitButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Submit")));

            submitButton.click();
            Thread.sleep(2000);

            // Click OK Popup
            System.out.println("Clicking OK Popup...");

            WebElement okButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("OK")));

            okButton.click();
            Thread.sleep(2000);

            System.out.println("Quantity updated successfully.");

        }
        catch (Exception e) {
            System.out.println("Error while clicking Pickup Quantity Orders: " + e.getMessage());
            throw e;
        }
    }
}