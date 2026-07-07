package com.AndroidTest.JCollectorProfileFlow;

import Base.BaseClassMobile;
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
                            "percent", 0.5
                    )
            );

            Thread.sleep(2000);

            // Click App Language (English)
            System.out.println("Clicking App Language...");

            WebElement englishBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("English")
                    )
            );

            englishBtn.click();

            System.out.println("✅ Language Dropdown Opened");

            // Select Arabic
            System.out.println("Selecting Arabic Language...");

            WebElement arabicBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("العربية")
                    )
            );

            arabicBtn.click();

            System.out.println("✅ Arabic Language Selected");

            Thread.sleep(3000);

            // Open Language Again (now showing العربية)
            System.out.println("Opening Language Option Again...");

            WebElement currentArabicBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("العربية")
                    )
            );

            currentArabicBtn.click();

            System.out.println("✅ Language Dropdown Opened");

            // Select English
            System.out.println("Selecting English Language...");

            WebElement englishOption = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("English")
                    )
            );

            englishOption.click();

            System.out.println("✅ English Language Selected");

        }
        catch (Exception e) {

            System.out.println("❌ Language Change Failed : " + e.getMessage());
            throw new RuntimeException("Language Change Failed", e);
        }
    }
}