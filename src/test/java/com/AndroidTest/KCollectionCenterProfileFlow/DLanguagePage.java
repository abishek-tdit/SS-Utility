package com.AndroidTest.KCollectionCenterProfileFlow;

import Base.BaseClassMobile;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DLanguagePage extends BaseClassMobile {

    public void changeLanguage() throws InterruptedException {

        try {

            // Click Language Menu Icon (English)
            WebElement menuIcon = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("Show menu")));

            menuIcon.click();
            System.out.println("✅ Language Menu Opened");

            // Select Arabic
            WebElement arabicBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().descriptionContains(\"العربية\")"
                            )
                    )
            );

            arabicBtn.click();

            Thread.sleep(3000);


            // Click Language/Menu Icon (Arabic)
            System.out.println("Opening Arabic Menu...");

            WebElement arabicMenuIcon = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("عرض القائمة")
                    )
            );

            arabicMenuIcon.click();

            System.out.println("✅ Arabic Menu Opened");


            // Select English
            System.out.println("Selecting English Language...");

            WebElement englishBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            AppiumBy.accessibilityId("English")
                    )
            );

            englishBtn.click();

            System.out.println("✅ English Language Selected");

        } catch (Exception e) {

            System.out.println("❌ Language Change Failed: " + e.getMessage());
            throw new RuntimeException("Language Change Failed", e);
        }
    }
}