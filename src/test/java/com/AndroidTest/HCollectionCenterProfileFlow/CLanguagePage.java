package com.AndroidTest.HCollectionCenterProfileFlow;

import Base.BaseClassMobile;
import Base.ExtentTestListener;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CLanguagePage extends BaseClassMobile {

    public void changeLanguage() throws InterruptedException {

        try {

            // =========================================================
            // 1. Click Language Menu Icon - English
            // =========================================================
            ExtentTestListener.logStep("Opening English Language Menu...");

            WebElement menuIcon = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Show menu")
                    )
            );

            menuIcon.click();

            ExtentTestListener.logStep("✅ Language Menu Opened");


            // =========================================================
            // 2. Click Arabic
            // =========================================================
            ExtentTestListener.logStep("Selecting Arabic Language...");

            WebElement arabicBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("العربية")
                    )
            );

            arabicBtn.click();

            ExtentTestListener.logStep("✅ Arabic Language Selected");


            // =========================================================
            // 3. Wait for Arabic Language to Load
            // =========================================================
            ExtentTestListener.logStep("Waiting for Arabic Language to Load...");

            WebElement arabicMenuIcon = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("عرض القائمة")
                    )
            );


            // =========================================================
            // 4. Click Language Menu Icon - Arabic
            // =========================================================
            ExtentTestListener.logStep("Opening Arabic Language Menu...");

            arabicMenuIcon.click();

            ExtentTestListener.logStep("✅ Arabic Menu Opened");


            // =========================================================
            // 5. Click English
            // =========================================================
            ExtentTestListener.logStep("Selecting English Language...");

            WebElement englishBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("English")
                    )
            );

            englishBtn.click();

            ExtentTestListener.logStep("✅ English Language Selected");


            // =========================================================
            // 6. Verify English Language Loaded
            // =========================================================
            wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Show menu")
                    )
            );

            ExtentTestListener.logStep(
                    "✅ Language Successfully Changed Back to English"
            );

        }
        catch (Exception e) {

            ExtentTestListener.logStep(
                    "❌ Language Change Failed: " + e.getMessage()
            );

            throw new RuntimeException(
                    "Language Change Failed",
                    e
            );
        }
    }
}
