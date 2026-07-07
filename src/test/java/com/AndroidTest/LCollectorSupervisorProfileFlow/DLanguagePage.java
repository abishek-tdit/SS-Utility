package com.AndroidTest.LCollectorSupervisorProfileFlow;

import Base.BaseClassMobile;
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
        System.out.println("Scrolling Down...");

        ((AndroidDriver) driver).findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"));

        Thread.sleep(2000);

        // Click English Language
        System.out.println("Clicking English Language...");

        WebElement english = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("English")));

        english.click();
        System.out.println("English Clicked");

        Thread.sleep(2000);

        // Select Arabic
        System.out.println("Selecting Arabic...");

        WebElement arabic = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("العربية")));

        arabic.click();
        System.out.println("Arabic Selected");

        Thread.sleep(3000);

        // Click Language Again (now showing Arabic)
        System.out.println("Opening Language Again...");

        WebElement languageArabic = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("العربية")));

        languageArabic.click();
        System.out.println("Language Menu Opened");

        Thread.sleep(2000);

        // Select English
        System.out.println("Selecting English...");

        WebElement englishAgain = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("English")));

        englishAgain.click();
        System.out.println("English Selected");

        Thread.sleep(3000);

        System.out.println("Language Change Completed Successfully.");
    }
}