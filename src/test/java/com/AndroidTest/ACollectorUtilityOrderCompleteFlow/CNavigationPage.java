package com.AndroidTest.ACollectorUtilityOrderCompleteFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import java.util.Map;

public class CNavigationPage extends BaseClassMobile {

    public void completeNavigation() {

        try {

            // Scroll to Start Navigation if required
            ExtentTestListener.logStep("Searching Start Navigation...");

            WebElement startNavigation = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))" +
                                    ".scrollIntoView(new UiSelector().description(\"Start Navigation\"))"
                    )
            );


            // Click Start Navigation Page 1
            ((io.appium.java_client.AppiumDriver) driver)
                    .executeScript(
                            "mobile: clickGesture",
                            Map.of(
                                    "elementId",
                                    ((RemoteWebElement) startNavigation).getId()
                            )
                    );

            ExtentTestListener.logStep(
                    "Start Navigation (Page 1) clicked"
            );


            // Second Start Navigation (if displayed)
            try {

                driver.findElement(
                        AppiumBy.xpath(
                                "//android.widget.Button[@content-desc='Start Navigation']")
                ).click();


                ExtentTestListener.logStep(
                        "Start Navigation (Page 2) clicked"
                );

            }
            catch(Exception ignored){

                ExtentTestListener.logStep(
                        "Second Start Navigation not available"
                );
            }


            // OK Popup
            driver.findElement(
                    AppiumBy.accessibilityId("OK")
            ).click();

            ExtentTestListener.logStep(
                    "OK clicked"
            );


            // Reached
            driver.findElement(
                    AppiumBy.accessibilityId("Reached")
            ).click();


            ExtentTestListener.logStep(
                    "Reached clicked"
            );


        }
        catch(Exception e){

            ExtentTestListener.logStep(
                    "Navigation failed : " + e.getMessage()
            );

            throw new RuntimeException(
                    "Navigation Flow Failed", e
            );
        }
    }
}