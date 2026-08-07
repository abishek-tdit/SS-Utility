package com.AndroidTest.LCollectorSupervisorProfileFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DLanguagePage extends BaseClassMobile {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    public void changeLanguage() throws InterruptedException {

        // Scroll Down
        ExtentTestListener.logStep("Scrolling Down...");

        ((AndroidDriver) driver).findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"));

        Thread.sleep(2000);

        // Click English Language
        ExtentTestListener.logStep("Clicking English Language...");

        WebElement english = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("English")));

        english.click();
        ExtentTestListener.logStep("English Clicked");

        Thread.sleep(2000);

        // Select Arabic
        ExtentTestListener.logStep("Selecting Arabic...");

        WebElement arabic = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("العربية")));

        arabic.click();
        ExtentTestListener.logStep("Arabic Selected");

        Thread.sleep(3000);

        // Click Language Again (now showing Arabic)
        ExtentTestListener.logStep("Opening Language Again...");

        WebElement languageArabic = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("العربية")));

        languageArabic.click();
        ExtentTestListener.logStep("Language Menu Opened");

        Thread.sleep(2000);

        // Select English
        ExtentTestListener.logStep("Selecting English...");

        WebElement englishAgain = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("English")));

        englishAgain.click();
        ExtentTestListener.logStep("English Selected");

        Thread.sleep(3000);

        ExtentTestListener.logStep("Language Change Completed Successfully.");
    }
}