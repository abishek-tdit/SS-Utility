package com.AndroidTest.ACollectorUtilityOrderCompleteFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class CNavigationPage extends BaseClassMobile {

    public void completeNavigation() {

        // Scroll and click Start Navigation (Page 1)
        try {
            driver.findElement(
                    new AppiumBy.ByAndroidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))" +
                                    ".scrollIntoView(new UiSelector().description(\"Start Navigation\"));"));
        }

        catch (Exception e) {
            System.out.println("Start Navigation already visible");
        }

        // Start Navigation (Page 1)
        WebElement startNavigation = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(
                        AppiumBy.accessibilityId("Start Navigation")));

        ((JavascriptExecutor) driver).executeScript("mobile: clickGesture", Map.of(
                "elementId", ((RemoteWebElement) startNavigation).getId()
        ));

        System.out.println("Start Navigation clicked");


        // Optional Start Navigation (Page 2)
        try {
            Thread.sleep(3000);

            WebElement startNav2 = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.xpath("//android.widget.Button[@content-desc='Start Navigation']")));

            startNav2.click();
            System.out.println("Start Navigation (Page 2) Clicked");

        }
        catch (Exception e) {
            System.out.println("Second Start Navigation not displayed, continuing...");
        }

        // OK Popup
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement okButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("OK")));

        okButton.click();

        // Reached
        WebElement reachedBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("Reached")));
        reachedBtn.click();
        System.out.println("Reached clicked");
    }
}