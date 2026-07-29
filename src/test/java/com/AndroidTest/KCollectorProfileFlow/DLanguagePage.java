package com.AndroidTest.KCollectorProfileFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DLanguagePage extends BaseClassMobile {

    public void changeLanguage() throws InterruptedException {

        try {

            driver.executeScript(
                    "mobile: scrollGesture",
                    java.util.Map.of(
                            "left", 100,
                            "top", 500,
                            "width", 500,
                            "height", 1000,
                            "direction", "down",
                            "percent", 0.5));

            Thread.sleep(2000);

            // Click App Language (English)
            ExtentTestListener.logStep("Clicking App Language...");

            WebElement englishBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("English")));

            englishBtn.click();

            ExtentTestListener.logStep("Language Dropdown Opened");

            // Select Arabic
            ExtentTestListener.logStep("Selecting Arabic Language...");

            WebElement arabicBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("العربية")));

            arabicBtn.click();

            ExtentTestListener.logStep("✅ Arabic Language Selected");

            Thread.sleep(3000);

            // Open Language Again (now showing العربية)
            ExtentTestListener.logStep("Opening Language Option Again...");

            WebElement currentArabicBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("العربية")));

            currentArabicBtn.click();

            ExtentTestListener.logStep("✅ Language Dropdown Opened");

            // Select English
            ExtentTestListener.logStep("Selecting English Language...");

            WebElement englishOption = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("English")));

            englishOption.click();

            ExtentTestListener.logStep("English Language Selected");

        }
        catch (Exception e)
        {
            ExtentTestListener.logStep("❌ Language Change Failed : " + e.getMessage());
            throw new RuntimeException("Language Change Failed", e);
        }
    }
}