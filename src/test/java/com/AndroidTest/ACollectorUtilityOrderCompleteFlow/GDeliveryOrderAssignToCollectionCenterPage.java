package com.AndroidTest.ACollectorUtilityOrderCompleteFlow;

import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class GDeliveryOrderAssignToCollectionCenterPage {

    AndroidDriver driver;
    WebDriverWait wait;

    public GDeliveryOrderAssignToCollectionCenterPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void openRequestOrdersAndRODO() throws InterruptedException {

        // Click Request Orders (RO)
        WebElement requestOrders = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Request Orders (RO)")));
        requestOrders.click();

        System.out.println("Clicked Request Orders (RO)");

        // Click RO - DO Tab
        WebElement roDoTab = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("RO - DO\nTab 3 of 3")));
        roDoTab.click();

        System.out.println("Clicked RO - DO Tab");

        ExtentTestListener.getTest().info("Request Orders and RO-DO Tab clicked successfully");

//=============================================================================================================================//
        //Tic-checkbox
        WebElement firstOrderCheckbox = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.widget.CheckBox\").instance(0)")));

        firstOrderCheckbox.click();

        System.out.println("Checkbox clicked for Order : AB-RO-60469");

//==============================================================================================================================//
        // Click Assign to CC
        WebElement assignToCC = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Assign to CC")));
        assignToCC.click();
        System.out.println("Clicked Assign to CC");

        // Select Collection Center
        WebElement cc = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().descriptionContains(\"TTFVaasan\")"
                        )
                )
        );

        driver.executeScript(
                "mobile: clickGesture",
                Map.of(
                        "elementId",
                        ((RemoteWebElement) cc).getId()
                )
        );

        System.out.println("Selected Collection Center - TTFVaasan");

        // Click Assign Button
        WebElement assignBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Assign")));
        assignBtn.click();
        System.out.println("Clicked Assign");

        // Click OK Popup
        WebElement okBtn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().description(\"OK\")"
                        )
                )
        );

        okBtn.click();

        System.out.println("Clicked OK Popup");

        Thread.sleep(4000);
        //back button
        WebElement backBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.view.View\").instance(6)")));

        backBtn.click();

        System.out.println("Clicked Back Button");

        ExtentTestListener.getTest().info("Order selected, assigned to Collection Center, and confirmed successfully");
    }
}