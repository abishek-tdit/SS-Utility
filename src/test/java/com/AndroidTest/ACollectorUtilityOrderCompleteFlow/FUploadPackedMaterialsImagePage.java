package com.AndroidTest.ACollectorUtilityOrderCompleteFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class FUploadPackedMaterialsImagePage extends BaseClassMobile {

    public void uploadImage() throws InterruptedException {

        //Enter Weight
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

        System.out.println("Please manually take photo and return to app...");

        Thread.sleep(15000);

        boolean sessionRestarted = false;

        try {

            System.out.println("Package = " + driver.getCurrentPackage());

            driver.getPageSource();

            System.out.println("UiAutomator2 Alive");

        }
        catch (Exception e) {

            System.out.println("UiAutomator2 Crashed");

            BaseClassMobile.restartSession();

            sessionRestarted = true;

            System.out.println("========== CURRENT PAGE SOURCE ==========");
            System.out.println(driver.getPageSource());
            System.out.println("========================================");
        }

        try {

            wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Submit"))).click();

            if (sessionRestarted) {
                System.out.println("Submit Clicked After Restart");
            } else {
                System.out.println("Submit Clicked");
            }
        }
        catch (Exception e) {

            System.out.println("Submit button not found");

            throw new RuntimeException(
                    "Submit button not found after session recovery");
        }
        Thread.sleep(5000);

        // Dashboard
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Go to Dashboard")
                )
        ).click();

        System.out.println("Dashboard Clicked");
    }
}
