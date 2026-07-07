package com.AndroidTest.ICollectionCenterDirectDeliveryOrderFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CCompleteOrder extends BaseClassMobile {

    // Submit Button
    By submitButton = AppiumBy.accessibilityId("Submit");

    // Proceed Button
    By proceedButton = AppiumBy.accessibilityId("PROCEED");

    // OK Popup Button
    By okButton = AppiumBy.accessibilityId("OK");

    // Click Submit
    public void clickSubmit() {

        try {

            System.out.println("Scrolling Until Submit Button Is Visible...");

            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))" +
                                    ".scrollIntoView(new UiSelector().description(\"Submit\"))"
                    )
            );

            System.out.println("Clicking Submit...");

            WebElement submit = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Submit")
                    )
            );

            submit.click();

            System.out.println("Submit Clicked Successfully");

        } catch (Exception e) {

            System.out.println("Failed To Click Submit : " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    // Click Proceed
    public void clickProceed() {

        try {

            System.out.println("Clicking PROCEED...");

            WebElement proceed = wait.until(
                    ExpectedConditions.elementToBeClickable(proceedButton)
            );

            proceed.click();

            System.out.println("PROCEED Clicked Successfully");

        } catch (Exception e) {

            System.out.println("Failed To Click PROCEED : " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    // Click OK Popup
    public void clickOkPopup() {

        try {

            System.out.println("Waiting 6 Seconds For Popup...");

            Thread.sleep(6000);

            System.out.println("Clicking OK Popup...");

            WebElement ok = wait.until(
                    ExpectedConditions.elementToBeClickable(okButton)
            );

            ok.click();

            System.out.println("OK Popup Clicked Successfully");

        } catch (Exception e) {

            System.out.println("Failed To Click OK Popup : " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}